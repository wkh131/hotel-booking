package com.github.wkh131.hotelbooking.listing.v1.common.validation;

public class ResourceIdValidator {

    private static final int MIN_ID_LENGTH_INC = 4;
    private static final int MAX_ID_LENGTH_INC = 63;

    public static void validateResourceId(String id) {
        isValidResourceId(id);
    }

    private static boolean isValidResourceId(String id) {
        int n = id.length();
        if (n < MIN_ID_LENGTH_INC || n > MAX_ID_LENGTH_INC) return false;
        if (!Character.isLowerCase(id.charAt(0))) return false;
        if (!Character.isLowerCase(id.charAt(n - 1))) return false;
        for (int i = 1; i < n - 1; i++) {
            char c = id.charAt(i);
            if (!(Character.isLowerCase(c) || Character.isDigit(c) || c == '-')) {
                return false;
            }
        }
        return true;
    }
}
