package org.example.api.apiimpl;

import okhttp3.Request;
import org.example.api.APIError;
import org.example.api.ITravelAdvisoryInfoAPI;
import org.example.api.entity.Country;
import org.example.api.response.TravelAdvisoryInfoResult;
import org.example.api.response.WikipediaSummaryResponse;

public class WikipediaSummaryApi implements ITravelAdvisoryInfoAPI {
    private static final String BASE_URL = "https://en.wikipedia.org/api/rest_v1";
    private final ResponseProvider<WikipediaSummaryResponse> responseProvider = new ResponseProvider<>();

    @Override
    public TravelAdvisoryInfoResult getTravelAdvisoryInfo(Country country) throws APIError {
        Request request = new Request.Builder()
            .url(BASE_URL + "/page/summary/" + country.name())
            .header("User-Agent", "KMM/1.0 (myemail@gmail.com)")
            .build();
        WikipediaSummaryResponse responseResult = responseProvider.provideResponseResult(request, WikipediaSummaryResponse.class);
        TravelAdvisoryInfoResult result = getTravelAdvisoryInfoResultFromResponseResult(responseResult);
        return result;
    }

    private TravelAdvisoryInfoResult getTravelAdvisoryInfoResultFromResponseResult(WikipediaSummaryResponse responseResult) {
        return new TravelAdvisoryInfoResult(
            responseResult.extract(),
            responseResult.originalImage().source()
        );
    }
}
