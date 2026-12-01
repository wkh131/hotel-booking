package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import io.grpc.StatusException;

public class UpdateRequestExpert<T, Message> implements UpdateRequestValidator<Message>,
        UpdateRequestMapper<T, Message> {
    @Override
    public void validate(UpdateRequest<Message> request) throws StatusException {
        // TODO: implement
    }

    @Override
    public T fromRequest(UpdateRequest<Message> request) {
        return null;
    }
}
