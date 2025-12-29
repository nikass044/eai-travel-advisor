package org.example.api.response;

import com.google.gson.annotations.SerializedName;

public record WorldTimeApiResponse(
    @SerializedName("datetime")
    String dateTimeString,
    @SerializedName("utc_offset")
    String utcOffset,
    @SerializedName("utc_datetime")
    String utcDateTime
) {
}
