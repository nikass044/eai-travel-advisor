package org.example.api;

import org.example.api.entity.Coordinates;
import org.example.api.entity.Country;
import org.example.api.response.WeatherInfoResult;

public interface IWeatherInfoAPI {
    WeatherInfoResult getWeatherInfo(Coordinates coordinates) throws APIError;
}
