# File Similarity Analyzer

## Overview

This project is a Spring Boot application that compares a reference text file (**File A**) with a collection of text files located in a specified directory. The application calculates a similarity score for each file and identifies the file that most closely matches the reference file.

The paths for the reference file and the pool directory are configured through the application properties.

---

## Tools & Technologies
- **Spring Boot** - Core framework
- **Docker** - Containerization
- **JUnit & Mockito** - Testing framework and mocking
- **Swagger / OpenAPI** - API Documentation

---

## Requirements

The comparison process follows these rules:

1. Only alphabetic sequences are considered valid words.
2. Word ordering is **ignored during comparison**.
3. A file containing exactly the same words as File A should receive a score of **100%**.
4. A file containing none of the words from File A should receive a score of **0%**.
5. Files containing additional words or missing words compared to File A should receive a score lower than **100%**.
6. The pool may contain between **1 and 20 files**.
7. Each file may contain up to **10 million words**.

---
##  Run Application
Before running the application, you need to generate the required test data files.
- 1 main reference file (`fileA.txt`)
- 20 pool files with different sizes and content patterns.
Run the following commands:
```bash
chmod +x generate_files.sh
./generate_files.sh
```

### Run with Docker
Launch the project using Docker Compose:
```bash
docker compose up --build -d
```
The API will be available at `http://localhost:8080` (with Swagger UI at `http://localhost:8080/swagger-ui.html`).


---
## Similarity Algorithm


### Why Jaccard Similarity?

The application uses the **Jaccard Similarity Coefficient** to calculate the similarity score between two files.

### Formula

```text
Similarity = (Intersection Size / Union Size) × 100
```

Where:

- **Intersection** = words that exist in both files.
- **Union** = all unique words that exist in either file.

### Example

File A:

```text
the quick brown fox
```

File B:

```text
the quick dog
```

Intersection:

```text
the, quick
```

Count = 2

Union:

```text
the, quick, brown, fox, dog
```

Count = 5

Similarity:

```text
(2 / 5) × 100 = 40%
```

---

## Data Structure Selection

### Why Use HashSet?

The application stores words using:

```java
Set<String> words = new HashSet<>();
```
### Benefits

#### 1. Fast Lookup - O(1)
#### 2. Automatic Duplicate Removal
#### 3. Order Does Not Matter
#### 4. Efficient Set Operations (Jaccard Operations)
