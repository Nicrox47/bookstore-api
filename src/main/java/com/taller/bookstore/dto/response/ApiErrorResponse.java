package com.taller.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Getter
@Builder
public class ApiErrorResponse {

    private final String status;
    private final int code;
    private final String message;
    private final List<String> errors;
    private final Instant timestamp;
    private final String path;

    public static ApiErrorResponse of(int code, String message, List<String> errors, String path) {
        return ApiErrorResponse.builder()
                .status("error")
                .code(code)
                .message(message)
                .errors(errors)
                .timestamp(Instant.now())
                .path(path)
                .build();
    }

    public static ApiErrorResponse of(int code, String message, String error, String path) {
        return of(code, message, List.of(error), path);
    }
}
