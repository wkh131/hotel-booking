package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

public interface CreateRequestMapper<T, Message> {
    T fromRequest(CreateRequest<Message> request);
}
