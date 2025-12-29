package org.example.api.response;

public record CountryInfoResult(
    String commonName,
    String officialName,
    String currencyName,
    String currencySymbol,
    String flagPng,
    String flagSvg,
    long population,
    String timezone,
    String capital,
    Double capitalLat,
    Double capitalLng
) {
}
