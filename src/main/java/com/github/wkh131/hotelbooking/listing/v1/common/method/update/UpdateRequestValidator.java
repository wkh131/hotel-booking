package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import io.grpc.StatusException;

public interface UpdateRequestValidator<Message> {
    void validate(UpdateRequest<Message> request) throws StatusException;
}
