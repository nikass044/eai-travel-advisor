package org.example.api.response;

public record TravelInfoResult(
    String name,
    String formattedAddress,
    String addressLine1,
    String addressLine2,
    String openingHours,
    String website,
    String description,
    String datasourceImage,
    String wikiImage
) {
}