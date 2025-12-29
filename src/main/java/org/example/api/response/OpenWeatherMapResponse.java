package org.example.api.response;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public record OpenWeatherMapResponse(
    double lat,
    double lon,
    String timezone,
    @SerializedName("timezone_offset")
    int timezoneOffset,
    Current current
) {
    public record Current(
        @SerializedName("dt")
        long dateTimeTimestamp,
        @SerializedName("sunrise")
        long sunriseTimestamp,
        @SerializedName("sunset")
        long sunsetTimestamp,
        double temp,
        @SerializedName("feels_like")
        double feelsLike,
        int pressure,
        int humidity,
        @SerializedName("dew_point")
        double dewPoint,
        double uvi,
        int clouds,
        int visibility,
        @SerializedName("wind_speed")
        double windSpeed,
        @SerializedName("wind_deg")
        int windDeg,
        @SerializedName("wind_gust")
        double windGust,
        List<Weather> weather
    ) {
        public record Weather(
            int id,
            String main,
            String description,
            String icon
        ) {}
    }
}

