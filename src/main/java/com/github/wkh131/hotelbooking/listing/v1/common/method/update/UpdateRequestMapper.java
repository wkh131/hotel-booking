package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

public interface UpdateRequestMapper<T, Message> {
    T fromRequest(UpdateRequest<Message> request);

    Message toResponse(T rModel);
}
