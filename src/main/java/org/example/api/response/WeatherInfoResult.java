package org.example.api.response;

public record WeatherInfoResult(
    double lat,
    double lon,
    String timezone,
    int timezoneOffset,
    long dateTimeTimestamp,
    long sunriseTimestamp,
    long sunsetTimestamp,
    double temp,
    double feelsLike,
    int pressure,
    int humidity,
    double dewPoint,
    double uvi,
    int clouds,
    int visibility,
    double windSpeed,
    int windDeg,
    double windGust,
    String weatherMain,
    String weatherDescription,
    String weatherIcon
) {
}

