package org.example.api.apiimpl;

import okhttp3.HttpUrl;
import okhttp3.Request;
import org.example.api.APIError;
import org.example.api.IWeatherInfoAPI;
import org.example.api.entity.Coordinates;
import org.example.api.response.OpenWeatherMapResponse;
import org.example.api.response.WeatherInfoResult;

public class OpenWeatherMapApi implements IWeatherInfoAPI {
    private static final String API_KEY = "c8c5376514ed7d82bf5505fda6d3eb8a";
    private static final String BASE_URL = "https://api.openweathermap.org/data/3.0";
    private final ResponseProvider<OpenWeatherMapResponse> responseProvider = new ResponseProvider<>();

    @Override
    public WeatherInfoResult getWeatherInfo(Coordinates coordinates) throws APIError {
        HttpUrl.Builder urlBuilder = HttpUrl.parse(BASE_URL + "/onecall").newBuilder();
        urlBuilder.addQueryParameter("lat", coordinates.lat().toString());
        urlBuilder.addQueryParameter("lon", coordinates.lng().toString());
        urlBuilder.addQueryParameter("appid", API_KEY);
        String url = urlBuilder.build().toString();

        Request request = new Request.Builder()
            .url(url)
            .build();
        OpenWeatherMapResponse response = responseProvider.provideResponseResult(request, OpenWeatherMapResponse.class);
        WeatherInfoResult result = getWeatherInfoResultFromOpenWeatherMapResponse(response);
        return result;
    }

    private WeatherInfoResult getWeatherInfoResultFromOpenWeatherMapResponse(OpenWeatherMapResponse response) {
        if (response == null || response.current() == null) {
            return null;
        }

        OpenWeatherMapResponse.Current current = response.current();
        String weatherMain = null;
        String weatherDescription = null;
        String weatherIcon = null;

        if (current.weather() != null && !current.weather().isEmpty()) {
            OpenWeatherMapResponse.Current.Weather weather = current.weather().get(0);
            weatherMain = weather.main();
            weatherDescription = weather.description();
            weatherIcon = weather.icon();
        }

        return new WeatherInfoResult(
            response.lat(),
            response.lon(),
            response.timezone(),
            response.timezoneOffset(),
            current.dateTimeTimestamp(),
            current.sunriseTimestamp(),
            current.sunsetTimestamp(),
            current.temp(),
            current.feelsLike(),
            current.pressure(),
            current.humidity(),
            current.dewPoint(),
            current.uvi(),
            current.clouds(),
            current.visibility(),
            current.windSpeed(),
            current.windDeg(),
            current.windGust(),
            weatherMain,
            weatherDescription,
            weatherIcon
        );
    }
}
