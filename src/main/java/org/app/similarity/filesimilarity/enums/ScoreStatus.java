package org.app.similarity.filesimilarity.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ScoreStatus {

    FILE_A("file-a", 200L * 1024 * 1024, new String[]{".txt"}, new String[]{"text/plain"}),
    POOL_FILE("pool", 200L * 1024 * 1024, new String[]{".txt"}, new String[]{"text/plain"});


    private final String directory;
    private final long maxSize;
    private final String[] allowedExtensions;
    private final String[] allowedMimeTypes;


    public boolean isValidExtension(String fileName) {
        if (fileName == null) {
            return false;
        }
        String lower = fileName.toLowerCase();
        for (String allowed : allowedExtensions) {
            if (lower.endsWith(allowed)) {
                return true;
            }
        }
        return false;
    }

    public boolean isValidMimeType(String mimeType) {
        if (mimeType == null) {
            return false;
        }
        for (String allowed : allowedMimeTypes) {
            if (allowed.equalsIgnoreCase(mimeType)) {
                return true;
            }
        }
        return false;
    }

    public boolean isValidSize(long sizeInBytes) {
        return sizeInBytes > 0 && sizeInBytes <= maxSize;
    }
}
