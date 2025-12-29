package org.example.api.response;

import java.util.List;
import java.util.Map;

public record RestCountriesResponse(
    Name name,
    Map<String, Currency> currencies,
    Flags flags,
    long population,
    List<String> timezones,
    List<String> capital,
    CapitalInfo capitalInfo
) {
    public record Name(
        String common,
        String official
    ) {}

    public record Currency(
        String name,
        String symbol
    ) {}

    public record Flags(
        String png,
        String svg
    ) {}

    public record CapitalInfo(
        List<Double> latlng
    ) {
        public Double lat() {
            if (latlng == null || latlng.size() != 2) {
                return null;
            }
            return latlng.get(0);
        }

        public Double lng() {
            if (latlng == null || latlng.size() != 2) {
                return null;
            }
            return latlng.get(1);
        }
    }
}

