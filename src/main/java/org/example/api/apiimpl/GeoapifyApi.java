package org.example.api.apiimpl;

import okhttp3.HttpUrl;
import okhttp3.Request;
import org.example.api.APIError;
import org.example.api.ITravelInfoAPI;
import org.example.api.entity.City;
import org.example.api.response.GeocodingResponse;
import org.example.api.response.PlacesResponse;
import org.example.api.response.TravelInfoResult;

public class GeoapifyApi implements ITravelInfoAPI {
    private static final String BASE_URL = "api.geoapify.com";
    private static final String TOKEN = "1bb0764336674a50af7eacc6d1366b1e";
    private final ResponseProvider<GeocodingResponse> geocodingResponseResponseProvider = new ResponseProvider<>();
    private final ResponseProvider<PlacesResponse> placesResponseResponseProvider = new ResponseProvider<>();

    @Override
    public TravelInfoResult getTravelInfo(City city) throws APIError {
        PlacesResponse response = getPlacesResponseForCity(city);
        TravelInfoResult result = getTravelInfoResultFromPlacesResponse(response);
        return result;
    }

    private TravelInfoResult getTravelInfoResultFromPlacesResponse(PlacesResponse response) {
        if (response == null) {
            return null;
        }
        if (response.features() == null) {
            return null;
        }
        if (response.features().isEmpty()) {
            return null;
        }

        PlacesResponse.Feature feature = response.features().getFirst();
        PlacesResponse.Properties props = feature.properties();

        String datasourceImage;
        if (props.datasource() != null && props.datasource().raw() != null) {
            datasourceImage = props.datasource().raw().image();
        } else {
            datasourceImage = null;
        }

        String wikiImage;
        if (props.wikiAndMedia() != null) {
            wikiImage = props.wikiAndMedia().image();
        } else {
            wikiImage = null;
        }

        return new TravelInfoResult(
            props.name(),
            props.formattedAddress(),
            props.addressLine1(),
            props.addressLine2(),
            props.openingHours(),
            props.website(),
            props.description(),
            datasourceImage,
            wikiImage
        );
    }

    private PlacesResponse getPlacesResponseForCity(City city) throws APIError {
        String placeId = getPlaceIdForCity(city);
        try {
            // sleeping to prevent api's rate limiter to kick off
            // TODO: implement retry with exponential backoff
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new APIError(e.getLocalizedMessage());
        }
        HttpUrl url = new HttpUrl.Builder()
            .scheme("https")
            .host(BASE_URL)
            .addPathSegment("v2")
            .addPathSegment("places")
            .addQueryParameter("categories", "tourism.sights")
            .addEncodedQueryParameter("filter", "place:" + placeId)
            .addQueryParameter("limit", "10")
            .addQueryParameter("apiKey", TOKEN)
            .build();
        Request request = new Request.Builder()
            .method("GET", null)
            .url(url)
            .build();
        PlacesResponse response = placesResponseResponseProvider.provideResponseResult(request, PlacesResponse.class);
        return response;
    }

    private String getPlaceIdForCity(City city) throws APIError {
       HttpUrl url = new HttpUrl.Builder()
            .scheme("https")
            .host(BASE_URL)
            .addPathSegment("v1")
            .addPathSegment("geocode")
            .addPathSegment("search")
            .addQueryParameter("text", city.name())
            .addQueryParameter("lang", "en")
            .addQueryParameter("limit", "10")
            .addQueryParameter("type", "city")
            .addQueryParameter("apiKey", TOKEN)
            .build();

        Request request = new Request.Builder()
            .method("GET", null)
            .url(url)
            .build();

        GeocodingResponse response = geocodingResponseResponseProvider.provideResponseResult(request, GeocodingResponse.class);

        if (response.features() != null && !response.features().isEmpty()) {
            String placeId = response.features().getFirst().properties().placeId();
            return placeId;
        }

        throw new APIError("No place found for city: " + city.name());
    }
}
