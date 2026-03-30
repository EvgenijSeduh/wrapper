package com.evgenij.text;


public final class Noun {
    private final String one;
    private final String few;
    private final String more;

    private static final String WORD_PATTERN = "[\\p{L}-]+";


    /**
     * @param one form is used with numbers ending in 1, except 11
     * @param few form is used with numbers ending in 2-4, except 12-24
     * @param more form is used with 0, 5-9 and 11-14
     * @throws IllegalArgumentException if any form is null, blank, or contains invalid characters
     */
    public Noun(String one, String few, String more) {
        this.one = validate(one, "one");
        this.few = validate(few, "few");
        this.more = validate(more, "more");


    }

    /**
     * @param number the integer used to select the noun form
     * @return noun form matching the given number
     */
    public String format(int number) {
        return number + " " + formatFor(number);
    }

    /**
     * @param number integer used to choose the noun form
     * @return noun form matching the given number
     */
    public String formatFor(int number) {
        int value = Math.abs(number) % 100;
        int lastDigit = value % 10;


        if (value >= 11 && value <= 14) {
            return more;
        }
        if (lastDigit == 1) {
            return one;
        }
        if (lastDigit >= 2 && lastDigit <= 4) {
            return few;
        }

        return more;
    }


    public String getOne() {
        return one;
    }

    public String getFew() {
        return few;
    }

    public String getMore() {
        return more;
    }

    @Override
    public String toString() {
        return one;
    }

    private static String validate(String value, String name) {
        if (value == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
        String normalStr = value.trim();

        if (normalStr.isEmpty()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        if (!normalStr.matches(WORD_PATTERN)) {
            throw new IllegalArgumentException(name + " must contain only letters or hyphen");
        }

        return normalStr;
    }
}