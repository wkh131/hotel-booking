package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.v1.common.request.CreateRequest;

public interface CreateRequestMapper<M, R> {
    M fromRequest(CreateRequest<R> request);
}
