package com.github.wkh131.hotelbooking.listing.v1.common.name;

import io.grpc.StatusException;

/**
 * Knows how to validate resource names, including their ids.
 */
public interface ResourceNameValidator {

    public static final int MIN_ID_LENGTH_INC = 4;
    public static final int MAX_ID_LENGTH_INC = 63;

    public static final int MAX_LENGTH_RESOURCE_NAME = 2048;

    /**
     * Validates the resource name.
     * @param resourceName the resource name to validate.
     * @throws StatusException if resource name is invalid.
     */
    void validateName(String resourceName) throws StatusException;

    /**
     * Validates the resource id, which is the last part of the resource name.
     * @param id the id to validate.
     * @throws StatusException if the id is invalid.
     */
    void validateResourceId(String id) throws StatusException;
}
