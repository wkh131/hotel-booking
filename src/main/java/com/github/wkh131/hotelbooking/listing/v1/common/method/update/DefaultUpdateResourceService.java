package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.request.Resource;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

public class DefaultUpdateResourceService<T, Message> implements UpdateResourceService<Message> {

    private final AuthorizationService authorizationService;

    private final ModelDao<T> resourceDao;

    private final UpdateRequestValidator<Message> requestValidator;

    private final UpdateRequestMapper<T, Message> requestMapper;

    private final ProtoMapper<T, Message> protoMapper;

    public DefaultUpdateResourceService(final AuthorizationService authorizationService,
                                        final ModelDao<T> resourceDao,
                                        final UpdateRequestValidator<Message> requestValidator,
                                        final UpdateRequestMapper<T, Message> requestMapper,
                                        final ProtoMapper<T, Message> protoMapper) {
        this.authorizationService = authorizationService;
        this.resourceDao = resourceDao;
        this.requestValidator = requestValidator;
        this.requestMapper = requestMapper;
        this.protoMapper = protoMapper;
    }

    @Override
    public void update(UpdateRequest<Message> request, StreamObserver<Message> responseObserver) {
        try {
            requestValidator.validate(request);

            Resource<Message> resource = request.getResource();
            // check authorization
            if (!authorizationService.isAuthorized(Action.MODIFY, resource.getName())) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                // validates and translates the protobuf message
                T rModel = requestMapper.fromRequest(request);

                // handle the update
                if (resourceDao.update(rModel)) {
                    responseObserver.onNext(requestMapper.toResponse(rModel));
                    responseObserver.onCompleted();
                } else {
                    responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
                }
            }
        } catch (StatusException e) {
            responseObserver.onError(e);
        }
    }
}
