package org.app.similarity.filesimilarity.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.app.similarity.filesimilarity.service.FileIndexerService;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/*
* Reads a text file and extracts unique alphabetic words into a HashSet.
* */

@Component
@Slf4j
public class TextFileIndexerServiceImpl implements FileIndexerService {

    // Split on any non-alphabetic character sequence
    private static final Pattern WORD_SPLITTER = Pattern.compile("[^a-zA-Z]+");



    public Set<String> buildWordSet(Path filePath) throws IOException {
        log.info("Indexing file: {}", filePath.toAbsolutePath());

        Set<String> wordSet = new HashSet<>();
        long lineCount = 0;

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ( (line = reader.readLine()) != null ){
                lineCount++;

                String[] tokens = WORD_SPLITTER.split(line);
                for (String token: tokens) {
                    if(!token.isEmpty()) {
                        wordSet.add(token.toLowerCase());
                    }
                }
            }
        }

        log.info("Indexed {} lines → {} unique words from: {}", lineCount, wordSet.size(), filePath.getFileName());
        return Collections.unmodifiableSet(wordSet);
    }
}
