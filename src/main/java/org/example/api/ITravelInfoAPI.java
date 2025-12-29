package org.example.api;

import org.example.api.entity.City;
import org.example.api.entity.Country;
import org.example.api.response.TravelInfoResult;

public interface ITravelInfoAPI {
    TravelInfoResult getTravelInfo(City city) throws APIError;
}
