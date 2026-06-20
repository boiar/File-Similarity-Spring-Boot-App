package org.app.similarity.filesimilarity.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Full comparison response containing ranked results and metadata")
public class MatchFileResponse {
    @Schema(description = "Path to the reference file (File A)", example = "/data/fileA.txt")
    private String fileAPath;

    @Schema(description = "Number of unique words in File A", example = "56")
    private int uniqueWordsInFileA;

    @Schema(description = "Number of pool files compared", example = "5")
    private int poolFilesCompared;

    @Schema(description = "Name of the best matching file", example = "document2.txt")
    private String bestMatch;

    @Schema(description = "Score of the best matching file", example = "95.00")
    private double bestMatchScore;

    @Schema(description = "All results sorted by score descending")
    private List<SimilarityResult> results;
}
