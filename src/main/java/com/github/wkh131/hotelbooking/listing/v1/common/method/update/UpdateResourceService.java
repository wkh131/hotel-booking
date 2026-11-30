package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import com.github.wkh131.hotelbooking.listing.v1.common.request.UpdateRequest;
import io.grpc.stub.StreamObserver;

/**
 * Handles update resource methods.
 * @param <R> the type of the resource message.
 */
public interface UpdateResourceService<R> {

    /**
     * Handles the update method.
     * @param request the request to handle.
     * @param responseObserver observer for providing responses or errors.
     */
    void update(UpdateRequest<R> request, StreamObserver<R> responseObserver);
}
