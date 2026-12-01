package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.v1.common.request.ResourceRequest;

import java.util.Optional;

/**
 * A CreateResourceRequest in a create method.
 *
 * @apiNote This is intended to simply be a mapper from the resource-specific CreateResourceRequest
 * messages to this generic one. It is assumed that the user of this request will do common validations of
 * these fields.
 *
 * @param <Message> the resource message that will be created.
 */
public interface CreateRequest<Message> extends ResourceRequest<Message> {

    /**
     * Gets the unique ID of the parent under which the resource will be added. The optional can be
     * non-empty but the value inside could be empty due to it not being specified.
     *
     * @return the non-empty ID of the parent if it can have one, otherwise empty.
     */
    Optional<String> getParentNameOpt();

    /**
     * Gets the field name of the id field.
     * @return the field name.
     */
    default String getIdFieldName() {
        return getResourceFieldName() + "_id";
    }

    /**
     * Gets the ID of the resource being created.
     * This is not the resource ID itself and is only required to be unique under the specified parent.
     * @return the ID of the resource.
     */
    String getId();
}
