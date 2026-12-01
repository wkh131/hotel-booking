package com.github.wkh131.hotelbooking.listing.v1.common.method.delete;

import com.github.wkh131.hotelbooking.listing.v1.common.request.NameRequest;

/**
 * A DeleteResourceRequest in a delete method.
 *
 * @apiNote This is intended to simply be a mapper from the resource-specific DeleteResourceRequest
 * messages to this generic one. It is assumed that the user of this request will do common validations of
 * these fields.
 */
public interface DeleteRequest extends NameRequest {
}
