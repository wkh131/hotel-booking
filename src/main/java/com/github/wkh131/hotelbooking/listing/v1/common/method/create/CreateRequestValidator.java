package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import io.grpc.StatusException;

public interface CreateRequestValidator<Message> {
    void validate(CreateRequest<Message> request) throws StatusException;
}
