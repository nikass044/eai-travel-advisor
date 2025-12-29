package org.example;

import org.example.api.*;
import org.example.api.apiimpl.*;
import org.example.api.entity.City;
import org.example.api.entity.Coordinates;
import org.example.api.entity.Country;
import org.example.api.entity.Timezone;
import org.example.api.response.*;

public class Main {
    private static ICountryInfoAPI countryInfoApi = new RestCountriesApi();
    private static IWeatherInfoAPI weatherInfoApi = new OpenWeatherMapApi();
    private static ITravelAdvisoryInfoAPI travelAdvisoryApi = new WikipediaSummaryApi();
    private static ITimeInfoAPI timeInfoApi = new WorldTimeApi();
    private static ITravelInfoAPI travelInfoApi = new GeoapifyApi();


    public static void main(String[] args) {
        try {
            Country country = new Country("Poland");
            CountryInfoResult countryInfoResult = countryInfoApi.getCountryInfo(country);
            System.out.println("Country info:" + countryInfoResult);

            Coordinates coordinates = new Coordinates(
                countryInfoResult.capitalLat(),
                countryInfoResult.capitalLng()
            );
            WeatherInfoResult weatherInfoResult = weatherInfoApi.getWeatherInfo(coordinates);
            System.out.println("Weather info:" + weatherInfoResult);

            TravelAdvisoryInfoResult travelAdvisoryInfoResult = travelAdvisoryApi.getTravelAdvisoryInfo(country);
            System.out.println("Travel advisory:" + travelAdvisoryInfoResult);

            Timezone timezone = new Timezone(weatherInfoResult.timezone());
            TimeInfoResult timeInfoResult = timeInfoApi.getTimeInfo(timezone);
            System.out.println("Time info result: " + timeInfoResult);

            City capital = new City(countryInfoResult.capital());
            TravelInfoResult travelInfoResult = travelInfoApi.getTravelInfo(capital);
            System.out.println("Travel info result: " + travelInfoResult);
        } catch (APIError e) {
            System.out.println("API error: " + e.getLocalizedMessage());
        } catch (Exception e) {
            System.out.println("Program threw an error: " + e.getLocalizedMessage());
        }
    }
}
