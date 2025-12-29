package org.example.api.apiimpl;

import okhttp3.Request;
import org.example.api.APIError;
import org.example.api.ICountryInfoAPI;
import org.example.api.entity.Country;
import org.example.api.response.CountryInfoResult;
import org.example.api.response.RestCountriesResponse;

import java.util.Map;

public class RestCountriesApi implements ICountryInfoAPI {
    private static final String BASE_URL = "https://restcountries.com/v3.1";
    private final ResponseProvider<RestCountriesResponse[]> responseProvider = new ResponseProvider<>();

    @Override
    public CountryInfoResult getCountryInfo(Country country) throws APIError {
        Request request = new Request.Builder()
            .url(BASE_URL + "/name/" + country.name())
            .build();
        RestCountriesResponse[] responses = responseProvider.provideResponseResult(request, RestCountriesResponse[].class);
        if (responses.length > 0) {
            CountryInfoResult result = getCountryInfoResultFromRestCountriesResponse(responses[0]);
            return result;
        }
        return null;
    }

    private CountryInfoResult getCountryInfoResultFromRestCountriesResponse(RestCountriesResponse response) {
        if (response == null) {
            return null;
        }

        String commonName = response.name() != null ? response.name().common() : null;
        String officialName = response.name() != null ? response.name().official() : null;

        String currencyName = null;
        String currencySymbol = null;
        if (response.currencies() != null && !response.currencies().isEmpty()) {
            Map.Entry<String, RestCountriesResponse.Currency> firstCurrency = response.currencies().entrySet().iterator().next();
            if (firstCurrency.getValue() != null) {
                currencyName = firstCurrency.getValue().name();
                currencySymbol = firstCurrency.getValue().symbol();
            }
        }

        String flagPng = response.flags() != null ? response.flags().png() : null;
        String flagSvg = response.flags() != null ? response.flags().svg() : null;

        String timezone = null;
        if (response.timezones() != null && !response.timezones().isEmpty()) {
            timezone = response.timezones().get(0);
        }

        String capital = null;
        if (response.capital() != null && !response.capital().isEmpty()) {
            capital = response.capital().getFirst();
        }

        Double capitalLat = response.capitalInfo() != null ? response.capitalInfo().lat() : null;
        Double capitalLng = response.capitalInfo() != null ? response.capitalInfo().lng() : null;

        return new CountryInfoResult(
            commonName,
            officialName,
            currencyName,
            currencySymbol,
            flagPng,
            flagSvg,
            response.population(),
            timezone,
            capital,
            capitalLat,
            capitalLng
        );
    }
}

