#!/bin/bash

# Setup relative paths based on your current project location
TARGET_DIR="./data"
POOL_DIR="$TARGET_DIR/pool"

# Ensure the target directory structure exists
mkdir -p "$POOL_DIR"

echo " Starting Full Test Data Generation inside: $TARGET_DIR"

# Helper function to safely write small baseline files
create_file_if_not_exists() {
    local file_path=$1
    local content=$2
    if [ -f "$file_path" ]; then
        echo "[Skipping] $(basename "$file_path") already exists."
    else
        echo "$content" > "$file_path"
        echo "[Created]  $(basename "$file_path")"
    fi
}

echo -e "\n--- Step 1: Creating Baseline File A ---"
create_file_if_not_exists "$TARGET_DIR/fileA.txt" "The quick brown fox jumps over the lazy dog alpha bravo charlie"

echo -e "\n--- Step 2: Creating Edge-Case Pool Files (01 to 07) ---"
create_file_if_not_exists "$POOL_DIR/file01.txt" "The quick brown fox jumps over the lazy dog alpha bravo charlie"
create_file_if_not_exists "$POOL_DIR/file02.txt" "charlie bravo alpha dog lazy the over jumps fox brown quick The"
create_file_if_not_exists "$POOL_DIR/file03.txt" "Delta echo foxtrot golf hotel india juliet kilo lima mike"
create_file_if_not_exists "$POOL_DIR/file04.txt" "12345 !@#\$% --__-- 999012"
create_file_if_not_exists "$POOL_DIR/file05.txt" "The quick brown fox jumps"
create_file_if_not_exists "$POOL_DIR/file06.txt" "The quick brown fox jumps over the lazy dog alpha bravo charlie delta echo foxtrot"
create_file_if_not_exists "$POOL_DIR/file07.txt" "THE, QUICK! BROWN... FOX? jumps over the lazy dog. alpha, bravo, charlie."

echo -e "\n--- Step 3: Generating Medium Non-Repeated Files (08 to 18) ---"

for ((i=8; i<=18; i++)); do
    FILE_PATH="$POOL_DIR/file$(printf "%02d" $i).txt"

    if [ -f "$FILE_PATH" ]; then
        echo "[Skipping] $(basename "$FILE_PATH") already exists."
    else
        echo "Generating 50,000 unique alphabetic words for $(basename "$FILE_PATH")..."

        awk -v start=$(( (i - 8) * 50000)) 'BEGIN {
            for(j=start; j<start+50000; j++) {
                n=j; w="";
                while(n>0) {
                    w=sprintf("%c", 97 + (n%26)) w;
                    n=int(n/26);
                }
                printf "%s ", (w==""?"a":w);
                if(j%20==0) print "";
            }
        }' > "$FILE_PATH"

        echo "[Created] $(basename "$FILE_PATH")"
    fi
done


echo -e "\n--- Step 4: Generating Max Constraint Stress Files (19 to 20 - 10M Unique Words) ---"

for i in {19..20}; do
    FILE_PATH="$POOL_DIR/file${i}.txt"

    if [ -f "$FILE_PATH" ]; then
        echo "[Skipping] file${i}.txt already exists."
    else
        echo "Generating 10,000,000 completely unique words for file${i}.txt..."
        echo "This creates a ~75MB file. Please hold on..."

        awk -v start=$((i * 10000000)) 'BEGIN {
            for(j=start; j<start+10000000; j++) {
                n=j; w="";
                while(n>0) {
                    w=sprintf("%c", 97 + (n%26)) w;
                    n=int(n/26);
                }
                printf "%s ", w;
                if(j%20==0) print "";
            }
        }' > "$FILE_PATH"

        echo "[Created] Heavy file${i}.txt with 10,000,000 non-repeated words."
    fi
done

echo " Execution Complete! All 20 files are ready inside $POOL_DIR"
