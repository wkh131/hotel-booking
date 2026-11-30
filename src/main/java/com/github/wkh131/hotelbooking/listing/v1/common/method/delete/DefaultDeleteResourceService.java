package com.github.wkh131.hotelbooking.listing.v1.common.method.delete;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.request.DeleteRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.name.ResourceNameExpert;
import com.google.protobuf.Empty;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

import java.util.Optional;

public class DefaultDeleteResourceService<M> implements DeleteResourceService {

    private final AuthorizationService authorizationService;

    private final ModelDao<M> resourceDao;

    private final ResourceNameExpert resourceNameExpert;

    public DefaultDeleteResourceService(final AuthorizationService authorizationService,
                                        final ModelDao<M> resourceDao,
                                        final ResourceNameExpert resourceNameExpert) {
        this.authorizationService = authorizationService;
        this.resourceDao = resourceDao;
        this.resourceNameExpert = resourceNameExpert;
    }

    @Override
    public void delete(DeleteRequest request, StreamObserver<Empty> responseObserver) {
        try {
            // validate name
            resourceNameExpert.validateResourceName(request.getName(), Optional.empty());

            // check authorization
            if (!authorizationService.isAuthorized(Action.MODIFY, request.getName())) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                // handle the request
                if (resourceDao.delete(request.getName())) {
                    responseObserver.onNext(Empty.getDefaultInstance());
                    responseObserver.onCompleted();
                } else {
                    responseObserver.onError(Status.NOT_FOUND.asRuntimeException());
                }
            }
        } catch (StatusException e) {
            responseObserver.onError(e);
        }
    }
}
