package com.github.wkh131.hotelbooking.listing.v1.common.validation;

import io.grpc.Status;
import io.grpc.StatusException;
import org.jspecify.annotations.NonNull;

import java.util.Arrays;
import java.util.Optional;

/**
 * Default implementation of {@link ResourceNameExpert}.
 * TODO: add tests
 */
public class DefaultResourceNameExpert implements ResourceNameExpert {

    public static final int MAX_LENGTH_RESOURCE_NAME = 2048;

    private static final int MIN_ID_LENGTH_INC = 4;
    private static final int MAX_ID_LENGTH_INC = 63;

    private static final char NAME_SEPARATOR = '/';

    private final String collectionName;

    public DefaultResourceNameExpert(String collectionName) {
        this.collectionName = collectionName;
    }

    @Override
    public void validateResourceId(@NonNull String id, String... fieldPath) throws StatusException {
        if (!isValidResourceId(id)) {
            // TODO: add description
            throw Status.INVALID_ARGUMENT.asException();
        }
    }

    @Override
    public void validateResourceName(String name, String... fieldPath) throws StatusException {
        fieldPath = addName(fieldPath);
        if (name.isEmpty()) {
            String path = makeFieldPath(fieldPath);
            String msg = String.format("%s is required", path);
            throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
        } else if (name.length() < MAX_LENGTH_RESOURCE_NAME) {
            String path = makeFieldPath(fieldPath);
            String msg = String.format("%s must be at most %d characters long", path,
                    MAX_LENGTH_RESOURCE_NAME);
            throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
        }
    }

    @Override
    public void validateParentResourceName(String parentName, String... fieldPath) throws StatusException {
        validateResourceName(parentName);
    }

    @Override
    public String makeName(Optional<String> parentNameOpt, String resourceId) {
        StringBuilder nameBuilder = new StringBuilder();
        if (parentNameOpt.isPresent()) {
            nameBuilder.append(parentNameOpt.get() + NAME_SEPARATOR);
        }
        nameBuilder.append(collectionName + NAME_SEPARATOR + resourceId);
        return nameBuilder.toString();
    }

    private static boolean isValidResourceId(@NonNull String id) {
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

    private static String @NonNull [] addName(String[] fieldNames) {
        fieldNames = Arrays.copyOf(fieldNames, fieldNames.length + 1);
        fieldNames[fieldNames.length - 1] = "name";
        return fieldNames;
    }

    private static String makeFieldPath(String[] fieldPath) {
        return String.join(".", fieldPath);
    }
}
