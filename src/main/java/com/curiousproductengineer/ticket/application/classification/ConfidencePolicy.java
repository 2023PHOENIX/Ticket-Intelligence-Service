package com.curiousproductengineer.ticket.application.classification;

public final class ConfidencePolicy {
    private ConfidencePolicy() {}

    public static final double MIN_CONFIDENCE = 0.75;

    public static boolean isConfident(double confidence) {
        return confidence >= MIN_CONFIDENCE;
    }
}
