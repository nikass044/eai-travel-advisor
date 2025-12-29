package org.example.api;

import org.example.api.entity.Country;
import org.example.api.response.CountryInfoResult;

public interface ICountryInfoAPI {
    CountryInfoResult getCountryInfo(Country country) throws APIError;
}
