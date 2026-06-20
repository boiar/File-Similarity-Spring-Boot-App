package org.app.similarity.filesimilarity.response;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.app.similarity.filesimilarity.config.SimilarityProperties;
import org.app.similarity.filesimilarity.service.FileIndexerService;
import org.app.similarity.filesimilarity.service.FileScorerService;
import org.app.similarity.filesimilarity.service.FileSimilarityService;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileSimilarityServiceImpl implements FileSimilarityService {

    private final SimilarityProperties properties;
    private final FileIndexerService fileIndexerService;
    private final FileScorerService fileScorerService;

    @Override
    public SimilarityResponse compare() throws IOException {
        Path filePath    = Paths.get(properties.getFileAPath()).toAbsolutePath();
        Path poolDirPath = Paths.get(properties.getPoolDirectory()).toAbsolutePath();


        return null;
    }
}
