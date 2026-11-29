package com.github.wkh131.hotelbooking.listing.v1.common.method.get;

import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.ModelDao;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ResourceNameExpert;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

public class DefaultGetResourceService<M, R> implements GetResourceService<R> {

    private final AuthorizationService authorizationService;

    private final ModelDao<M> resourceDao;

    private final ResourceNameExpert resourceNameExpert;

    private final ProtoMapper<M, R> protoMapper;

    public DefaultGetResourceService(final AuthorizationService authorizationService,
                                     final ModelDao<M> resourceDao,

                                     final ResourceNameExpert resourceNameExpert,
                                     final ProtoMapper<M, R> protoMapper) {
        this.authorizationService = authorizationService;
        this.resourceDao = resourceDao;
        this.resourceNameExpert = resourceNameExpert;
        this.protoMapper = protoMapper;
    }

    @Override
    public void get(GetRequest request, StreamObserver<R> responseObserver) {
        try {
            // validate name
            resourceNameExpert.validateResourceName(request.getName());

            // check authorization
            if (!authorizationService.isAuthorized(Action.READ, request.getName())) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                // handle the request
                resourceDao.get(request.getName())
                           .map(protoMapper::toProto)
                           .ifPresentOrElse(responseObserver::onNext,
                                   () -> responseObserver.onError(Status.NOT_FOUND.asRuntimeException()));
                responseObserver.onCompleted();
            }
        } catch (StatusException e) {
            responseObserver.onError(e);
        }
    }
}
