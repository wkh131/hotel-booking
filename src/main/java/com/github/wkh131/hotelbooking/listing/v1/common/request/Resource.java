package com.github.wkh131.hotelbooking.listing.v1.common.request;

/**
 * A resource as specified in REST architectural style.
 * @param <R> the type of the resource.
 */
public interface Resource<R> {

    /**
     * Gets the unique name of the resource.
     * @return the unique name of the resource.
     */
    String getName();

    /**
     * Gets the resource.
     * @return the resource.
     */
    R get();
}
