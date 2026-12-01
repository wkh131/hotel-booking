package com.github.wkh131.hotelbooking.listing.v1.common.request;

/**
 * A request that specifies a resource whose field name is also specified.
 * @param <Message> the resource message.
 */
public interface ResourceRequest<Message> {

    /**
     * Gets the field name for the resource.
     * @return the field name.
     */
    String getResourceFieldName();

    /**
     * Gets the resource.
     * @return the resource.
     */
    Resource<Message> getResource();
}
