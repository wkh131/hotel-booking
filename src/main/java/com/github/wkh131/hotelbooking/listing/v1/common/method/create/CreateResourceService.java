package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.v1.common.request.CreateRequest;
import io.grpc.stub.StreamObserver;

/**
 * Handles create resource methods.
 * @param <Proto> the type of the resource message.
 */
public interface CreateResourceService<Proto> {

    /**
     * Handles the create method.
     * @param request the request to handle.
     * @param responseObserver observer for providing responses or errors.
     */
    void create(CreateRequest<Proto> request, StreamObserver<Proto> responseObserver);
}
