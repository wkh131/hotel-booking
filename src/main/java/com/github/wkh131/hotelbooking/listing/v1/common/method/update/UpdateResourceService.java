package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import io.grpc.stub.StreamObserver;

/**
 * Handles update resource methods.
 * @param <Message> the type of the resource message.
 */
public interface UpdateResourceService<Message> {

    /**
     * Handles the update method.
     * @param request the request to handle.
     * @param responseObserver observer for providing responses or errors.
     */
    void update(UpdateRequest<Message> request, StreamObserver<Message> responseObserver);
}
