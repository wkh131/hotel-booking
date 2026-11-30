package com.github.wkh131.hotelbooking.listing.v1.common.validation;

import com.github.wkh131.hotelbooking.listing.v1.common.request.ResourceRequest;
import io.grpc.Status;
import io.grpc.StatusException;

public class ValidationUtils {
    public static <R> void validateResourceRequest(ResourceRequest<R> request) throws StatusException {
        if (request.getResource().get() == null) {
            String msg = String.format("%s is required", request.getResourceFieldName());
            throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
        }
    }
}
