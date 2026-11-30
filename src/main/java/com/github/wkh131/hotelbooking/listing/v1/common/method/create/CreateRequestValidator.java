package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.v1.common.request.CreateRequest;
import io.grpc.StatusException;

public interface CreateRequestValidator<R> {
    void validate(CreateRequest<R> request) throws StatusException;
}
