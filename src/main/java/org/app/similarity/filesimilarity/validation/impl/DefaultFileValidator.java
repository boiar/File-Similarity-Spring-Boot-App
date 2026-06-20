package org.app.similarity.filesimilarity.validation.impl;

import lombok.extern.slf4j.Slf4j;
import org.apache.tika.Tika;
import org.app.similarity.filesimilarity.enums.FileType;
import org.app.similarity.filesimilarity.exception.FileStorageErrorCode;
import org.app.similarity.filesimilarity.exception.FileStorageException;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

@Component
@Slf4j
public class FileValidator {


    public void validateFilePath(Path filePath) throws IOException {

    }

    public void validateDirPath(Path dir) throws IOException {
        if (!Files.exists(dir)) {
            throw new IOException("Pool directory not found: " + dir);
        }
        if (!Files.isDirectory(dir)) {
            throw new IOException("Pool path is not a directory: " + dir);
        }
    }


}
