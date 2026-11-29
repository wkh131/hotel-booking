package com.github.wkh131.hotelbooking.listing.v1.common.method.get;

import com.github.wkh131.hotelbooking.listing.v1.common.request.NameRequest;

/**
 * A GetResourceRequest in a get method.
 *
 * @apiNote This is intended to simply be a mapper from the resource-specific GetResourceRequest
 * messages to this generic one. It is assumed that the user of this request will do common validations of
 * these fields.
 */
public interface GetRequest extends NameRequest {
}
