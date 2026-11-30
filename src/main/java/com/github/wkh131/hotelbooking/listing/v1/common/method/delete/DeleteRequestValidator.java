package com.github.wkh131.hotelbooking.listing.v1.common.method.delete;

import com.github.wkh131.hotelbooking.listing.v1.common.request.DeleteRequest;
import io.grpc.StatusException;

public interface DeleteRequestValidator {
    void validate(DeleteRequest request) throws StatusException;
}
