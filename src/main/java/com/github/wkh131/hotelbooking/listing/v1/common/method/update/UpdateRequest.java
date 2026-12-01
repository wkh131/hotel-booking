package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import com.github.wkh131.hotelbooking.listing.v1.common.request.ResourceRequest;

/**
 * An UpdateResourceRequest in an update method.
 *
 * @apiNote This is intended to simply be a mapper from the resource-specific UpdateResourceRequest
 * messages to this generic one. It is assumed that the user of this request will do common validations of
 * these fields.
 *
 * @param <Message> the resource message that will be updated.
 */
public interface UpdateRequest<Message> extends ResourceRequest<Message> {
}
