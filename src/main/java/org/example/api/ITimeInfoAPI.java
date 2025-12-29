package org.example.api;

import org.example.api.entity.Country;
import org.example.api.entity.Timezone;
import org.example.api.response.TimeInfoResult;

public interface ITimeInfoAPI {
    TimeInfoResult getTimeInfo(Timezone timezone) throws APIError;
}
