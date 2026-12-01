package com.github.wkh131.hotelbooking.listing.v1.common.validation.name;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import io.grpc.StatusException;

import java.util.Optional;

/**
 * Knows how to validate and create resource names.
 */
public interface ResourceNameExpertDep {

    /**
     * Validates that the resource name matches an expected pattern.
     *
     * @param name the name to validate.
     * @param fieldPathOpt the possibly empty (if top level) ordered list of parent field names leading to
     *                     the name field.
     * @throws StatusException if not a valid name.
     */
    void validateResourceName(String name,
                              Optional<ImmutableLinkedListNode<String>> fieldPathOpt) throws StatusException;

    /**
     * Validates that the parent resource name matches an expected pattern.
     * @param parentName the name to validate.
     * @param fieldPathOpt the possibly empty (if top level) ordered list of parent field names leading to
     *                     the parent name field.
     * @throws StatusException if not a valid name.
     */
    void validateParentResourceName(String parentName,
                                    Optional<ImmutableLinkedListNode<String>> fieldPathOpt) throws StatusException;

    /**
     * Validates that the id.
     * @param id the id string to validate.
     * @param fieldPath the ordered list of field names leading to and including the id field name.
     * @throws StatusException if not a valid id.
     */
    void validateResourceId(String id, ImmutableLinkedListNode<String> fieldPath) throws StatusException;

    /**
     * Creates a valid resource name. It is assumed that the parentName and resourceId values are validated
     * prior to attempting to create a full unique resource name.
     * @param parentNameOpt the name of the parent under which the resource will be.
     * @param resourceId the id of the resource.
     * @return a valid resource name.
     */
    String makeName(Optional<String> parentNameOpt, String resourceId);
}
