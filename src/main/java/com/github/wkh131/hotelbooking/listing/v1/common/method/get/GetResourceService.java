package com.github.wkh131.hotelbooking.listing.v1.common.method.get;

import io.grpc.stub.StreamObserver;

/**
 * Handles get resource methods.
 * @param <Message> the type of the resource message.
 */
public interface GetResourceService<Message> {

    /**
     * Handles the get method.
     * @param request the request to handle.
     * @param responseObserver observer for providing responses or errors.
     */
    void get(GetRequest request, StreamObserver<Message> responseObserver);
}
