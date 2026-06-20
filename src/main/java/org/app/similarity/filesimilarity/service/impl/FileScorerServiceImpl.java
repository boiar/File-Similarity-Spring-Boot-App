package org.app.similarity.filesimilarity.service.impl;

import org.app.similarity.filesimilarity.response.SimilarityResult;

import java.nio.file.Path;
import java.util.Set;

/**
 * Computes the similarity between a candidate file and a reference word set.
 */
public interface FileScorerServiceImpl {

    /**
     * Scores a candidate file against a reference set of words.
     *
     * @param poolFilePath the file to evaluate
     * @param fileAWords the reference set of unique words;
     * @return the similarity result
     */
    SimilarityResult score(Path poolFilePath, Set<String> fileAWords);
}
