package com.github.wkh131.hotelbooking.listing.v1.common.method.get;

import io.grpc.StatusException;

public interface GetRequestValidator {
    void validate(GetRequest request) throws StatusException;
}
