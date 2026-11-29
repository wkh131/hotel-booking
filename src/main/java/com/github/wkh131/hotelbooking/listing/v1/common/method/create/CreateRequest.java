package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.v1.common.request.ResourceRequest;
import org.jspecify.annotations.NullMarked;

import java.util.Optional;

/**
 * A CreateResourceRequest in a create method.
 *
 * @apiNote This is intended to simply be a mapper from the resource-specific CreateResourceRequest
 * messages to this generic one. It is assumed that the user of this request will do common validations of
 * these fields.
 *
 * @param <R> the resource message that will be created.
 */
@NullMarked
public interface CreateRequest<R> extends ResourceRequest<R> {

    /**
     * Gets the unique ID of the parent under which the resource will be added. The optional can be
     * non-empty but the value inside could be empty due to it not being specified.
     *
     * @return the non-empty ID of the parent if it can have one, otherwise empty.
     */
    Optional<String> getParentNameOpt();

    /**
     * Gets the ID of the resource being created.
     * This is not the resource ID itself and is only required to be unique under the specified parent.
     * @return the ID of the resource.
     */
    String getId();
}
