package org.example.api.response;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public record GeocodingResponse(
    @SerializedName("type")
    String type,
    
    @SerializedName("features")
    List<Feature> features,
    
    @SerializedName("query")
    Query query
) {
    public record Feature(
        @SerializedName("type")
        String type,
        
        @SerializedName("properties")
        Properties properties,
        
        @SerializedName("geometry")
        Geometry geometry,
        
        @SerializedName("bbox")
        List<Double> bbox
    ) {}
    
    public record Properties(
        @SerializedName("place_id")
        String placeId,
        
        @SerializedName("country")
        String country,
        
        @SerializedName("country_code")
        String countryCode,
        
        @SerializedName("city")
        String city,
        
        @SerializedName("lat")
        Double lat,
        
        @SerializedName("lon")
        Double lon,
        
        @SerializedName("formatted")
        String formatted
    ) {}
    
    public record Geometry(
        @SerializedName("type")
        String type,
        
        @SerializedName("coordinates")
        List<Double> coordinates
    ) {}
    
    public record Query(
        @SerializedName("text")
        String text
    ) {}
}