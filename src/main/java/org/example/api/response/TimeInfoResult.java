package org.example.api.response;

public record TimeInfoResult(
    String dateTimeString,
    String utcOffset,
    String utcDateTime
) {
}
