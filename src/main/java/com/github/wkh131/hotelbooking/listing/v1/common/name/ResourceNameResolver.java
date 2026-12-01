package com.github.wkh131.hotelbooking.listing.v1.common.name;

import java.util.Optional;

/**
 * Knows how to resolve resource names.
 */
public interface ResourceNameResolver {

    /**
     * Resolves the resource name.
     * @param parentNameOpt the resource name of the parent (possibly empty if this is a top level resource).
     * @param resourceId the id of the resource to be created, which must be unique within the parent
     *                   collection.
     * @return the resolved resource name.
     */
    String resolveName(Optional<String> parentNameOpt, String resourceId);
}
