package org.example.api.apiimpl;

import com.google.gson.Gson;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.example.api.APIError;

import java.util.concurrent.TimeUnit;

public class ResponseProvider<T> {
    private static final int OK_CODE = 200;
    private final OkHttpClient client = makeOkHttpClient();
    private final Gson gson = new Gson();

    public T provideResponseResult(Request request, Class<T> responseClass) throws APIError {
        Call call = client.newCall(request);
        try (Response response = call.execute()) {
            if (response.code() == OK_CODE) {
                String responseBody = response.body().string();
                return gson.fromJson(responseBody, responseClass);
            } else {
                throw new APIError("Api returned code " + response.code() + ".\nMessage: " + response.message() + "\nHeaders: " + response.headers());
            }
        } catch (Exception e) {
            throw new APIError(e.getLocalizedMessage());
        }
    }

    private OkHttpClient makeOkHttpClient() {
        return new OkHttpClient.Builder()
            .readTimeout(30, TimeUnit.SECONDS)
            .build();
    }
}
