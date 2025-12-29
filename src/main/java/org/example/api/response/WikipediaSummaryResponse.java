package org.example.api.response;

import com.google.gson.annotations.SerializedName;

public record WikipediaSummaryResponse(
    String extract,
    @SerializedName("originalimage")
    OriginalImage originalImage
) {
    public record OriginalImage(
        String source,
        int width,
        int height
    ) {}
}

