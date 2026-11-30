package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import com.github.wkh131.hotelbooking.listing.v1.common.request.UpdateRequest;
import io.grpc.StatusException;

public interface UpdateRequestValidator<R> {
    void validate(UpdateRequest<R> request) throws StatusException;
}
