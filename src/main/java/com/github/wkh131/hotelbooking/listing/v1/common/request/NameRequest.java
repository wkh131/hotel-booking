package com.github.wkh131.hotelbooking.listing.v1.common.request;

import org.jspecify.annotations.NonNull;

public interface NameRequest {
    /**
     * Gets the unique ID of the resource being deleted.
     * @return the unique ID of the resource.
     */
    @NonNull String getName();
}
