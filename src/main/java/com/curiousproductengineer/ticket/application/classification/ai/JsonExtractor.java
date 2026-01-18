package com.curiousproductengineer.ticket.application.classification.ai;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class JsonExtractor {
    private static final Pattern JSON_PATTERN =
            Pattern.compile("\\{[\\s\\S]*?}");


    public static String extract(String json) {
        if (json == null) {
            throw new IllegalArgumentException("json cannot be null");
        }

        Matcher matcher = JSON_PATTERN.matcher(json);

        if (matcher.find()) {
            return matcher.group();
        }
        throw new IllegalArgumentException("Invalid JSON String: " + json);
    }
}
