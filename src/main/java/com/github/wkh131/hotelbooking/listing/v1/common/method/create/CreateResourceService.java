package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import io.grpc.stub.StreamObserver;

/**
 * Handles create resource methods.
 * @param <R> the type of the resource message.
 */
public interface CreateResourceService<R> {

    /**
     *
     * @param request
     * @param responseObserver
     */
    void create(CreateRequest<R> request, StreamObserver<R> responseObserver);
}
