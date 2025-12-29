package org.example.api.response;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public record PlacesResponse(
    @SerializedName("features")
    List<Feature> features
) {
    public record Feature(
        @SerializedName("properties")
        Properties properties
    ) {}

    public record Properties(
        @SerializedName("name")
        String name,

        @SerializedName("formatted")
        String formattedAddress,

        @SerializedName("address_line1")
        String addressLine1,

        @SerializedName("address_line2")
        String addressLine2,

        @SerializedName("opening_hours")
        String openingHours,

        @SerializedName("website")
        String website,

        @SerializedName("description")
        String description,

        @SerializedName("datasource")
        Datasource datasource,

        @SerializedName("wiki_and_media")
        WikiAndMedia wikiAndMedia
    ) {}

    public record Datasource(
        @SerializedName("raw")
        Raw raw
    ) {
        public record Raw(
            @SerializedName("image")
            String image
        ) {}
    }

    public record WikiAndMedia(
        @SerializedName("image")
        String image
    ) {}
}