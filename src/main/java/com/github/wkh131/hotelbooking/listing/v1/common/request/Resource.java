package com.github.wkh131.hotelbooking.listing.v1.common.request;

/**
 * A resource as specified in REST architectural style.
 * @param <Message> the type of the resource.
 */
public interface Resource<Message> {

    /**
     * Gets the unique name of the resource.
     * @return the unique name of the resource.
     */
    String getName();

    /**
     * Gets the resource.
     * @return the resource.
     */
    Message get();
}
