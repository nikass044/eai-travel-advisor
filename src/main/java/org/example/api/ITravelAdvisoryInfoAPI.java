package org.example.api;

import org.example.api.entity.Country;
import org.example.api.response.TravelAdvisoryInfoResult;

public interface ITravelAdvisoryInfoAPI {
    TravelAdvisoryInfoResult getTravelAdvisoryInfo(Country country) throws APIError;
}
