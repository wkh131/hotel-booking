package com.github.wkh131.hotelbooking.listing.v1.common.method.get;

import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateRequest;

public interface GetRequestMapper<T, Message> {
    T fromRequest(CreateRequest<Message> request);

    Message toResponse(T rModel);
}
