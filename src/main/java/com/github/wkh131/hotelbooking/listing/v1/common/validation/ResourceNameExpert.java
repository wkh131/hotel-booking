package com.github.wkh131.hotelbooking.listing.v1.common.validation;

import io.grpc.StatusException;

import java.util.Optional;

/**
 * Knows how to validate and create resource names.
 */
public interface ResourceNameExpert {

    /**
     * Validates that the resource name matches the expected pattern.
     *
     * @param name the name to validate.
     * @param fieldPath the ordered list of parent fields leading to the name field.
     * @throws StatusException if not a valid name.
     */
    void validateResourceName(String name, ImmutableLinkedListNode parent) throws StatusException;

    /**
     * Validates that the parent resource name matches the expected pattern.
     * @param parentName the name to validate.
     * @param fieldPath the ordered list of parent fields leading to the parentName field.
     * @throws StatusException if not a valid name.
     */
    void validateParentResourceName(String parentName, ImmutableLinkedListNode parent) throws StatusException;

    /**
     * Validates that the id string conforms to RFC-1034 DNS labels and has no upper case letters.
     * Valid characters are in /[a-z][0-9]-/ and length between 4-63.
     * This is the string used in the last part of the resource name.
     *
     * @param id the id string to validate.
     * @return true if valid, otherwise false.
     */
    void validateResourceId(String id, ImmutableLinkedListNode field) throws StatusException;

    /**
     * Creates a valid resource name. It is assumed that the parentName and resourceId values are validated
     * prior to attempting to create a full unique resource name.
     * @param parentNameOpt the name of the parent under which the resource will be.
     * @param resourceId the id of the resource.
     * @return a valid resource name.
     */
    String makeName(Optional<String> parentNameOpt, String resourceId);
}
