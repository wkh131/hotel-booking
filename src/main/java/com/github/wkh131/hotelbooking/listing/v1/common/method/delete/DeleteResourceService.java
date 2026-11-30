package com.github.wkh131.hotelbooking.listing.v1.common.method.delete;

import com.github.wkh131.hotelbooking.listing.v1.common.request.DeleteRequest;
import com.google.protobuf.Empty;
import io.grpc.stub.StreamObserver;

/**
 * Handles delete resource methods.
 */
public interface DeleteResourceService {

    /**
     * Handles the delete method.
     * @param request the request to handle.
     * @param responseObserver observer for providing responses or errors.
     */
    void delete(DeleteRequest request, StreamObserver<Empty> responseObserver);
}
