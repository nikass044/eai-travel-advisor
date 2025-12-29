package org.example.api.apiimpl;

import okhttp3.Request;
import org.example.api.APIError;
import org.example.api.ITimeInfoAPI;
import org.example.api.entity.Timezone;
import org.example.api.response.TimeInfoResult;
import org.example.api.response.WorldTimeApiResponse;

public class WorldTimeApi implements ITimeInfoAPI {
    private static String BASE_URL = "https://world-time-api3.p.rapidapi.com";
    private static String TOKEN = "5884338cd7msh9fb765b3e00c544p1f168ejsn8584d658c3d1";
    private final ResponseProvider<WorldTimeApiResponse> responseProvider = new ResponseProvider<>();

    @Override
    public TimeInfoResult getTimeInfo(Timezone timezone) throws APIError {
        String url = BASE_URL + "/timezone/" + timezone.name();
        Request request = new Request.Builder()
            .url(url)
            .header("x-rapidapi-host", "world-time-api3.p.rapidapi.com")
            .header("x-rapidapi-key", TOKEN)
            .build();
        WorldTimeApiResponse response = responseProvider.provideResponseResult(request, WorldTimeApiResponse.class);
        TimeInfoResult result = getTimeInfoResultFromWorldTimeApiResponse(response);
        return result;
    }

    private TimeInfoResult getTimeInfoResultFromWorldTimeApiResponse(WorldTimeApiResponse response) {
        return new TimeInfoResult(
            response.dateTimeString(),
            response.utcOffset(),
            response.utcDateTime()
        );
    }
}
