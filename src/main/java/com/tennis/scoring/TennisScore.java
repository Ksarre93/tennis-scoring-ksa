package com.tennis.scoring;

/**
 * Énumération des différents scores possibles au tennis.
 */
public enum TennisScore {
    LOVE("0"),
    FIFTEEN("15"),
    THIRTY("30"),
    FORTY("40"),
    ADVANTAGE("Advantage"),
    DEUCE("Deuce");

    private final String displayValue;

    TennisScore(String displayValue) {
        this.displayValue = displayValue;
    }

    public String getDisplayValue() {
        return displayValue;
    }

    @Override
    public String toString() {
        return displayValue;
    }
}
