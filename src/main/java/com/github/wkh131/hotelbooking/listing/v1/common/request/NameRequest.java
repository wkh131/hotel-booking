package com.github.wkh131.hotelbooking.listing.v1.common.request;

import org.jspecify.annotations.NonNull;

/**
 * Represents a request that contains only the unique name of a resource.
 */
public interface NameRequest {
    
    /**
     * Gets the unique name of the resource being deleted.
     * @return the unique name of the resource.
     */
    @NonNull String getName();
}
