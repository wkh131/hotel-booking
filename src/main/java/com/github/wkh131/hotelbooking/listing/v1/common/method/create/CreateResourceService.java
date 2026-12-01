package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import io.grpc.stub.StreamObserver;

/**
 * Handles create resource methods.
 * @param <Message> the type of the resource message.
 */
public interface CreateResourceService<Message> {

    /**
     * Handles the create method.
     * @param request the request to handle.
     * @param responseObserver observer for providing responses or errors.
     */
    void create(CreateRequest<Message> request, StreamObserver<Message> responseObserver);
}
