package com.example.crud.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public final class ControllerHelper {
    private ControllerHelper() {
    }

    // Trims input and converts null to empty string so validation is safe.
    public static String trimValue(String value) {
        return value == null ? "" : value.trim();
    }

    // Small validation to keep the demo simple and readable.
    public static boolean isValidUserInput(String name, String email, String country) {
        return !name.isEmpty()
                && !country.isEmpty()
                && !email.isEmpty()
                && email.contains("@");
    }

    // Encodes message text before sending it in URL query params.
    public static String encode(String text) {
        return URLEncoder.encode(text, StandardCharsets.UTF_8);
    }
}
