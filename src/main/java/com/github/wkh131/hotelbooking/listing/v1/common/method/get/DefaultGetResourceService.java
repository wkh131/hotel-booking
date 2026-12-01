package com.github.wkh131.hotelbooking.listing.v1.common.method.get;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameValidatorFactory;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

import java.util.Optional;

public class DefaultGetResourceService<T, Message> implements GetResourceService<Message> {

    private static final String NAME_FIELD = "name";

    private final AuthorizationService authorizationService;

    private final ModelDao<T> resourceDao;

    private final ResourceNameValidatorFactory resourceNameValidatorFactory;

    private final ProtoMapper<T, Message> protoMapper;

    public DefaultGetResourceService(final AuthorizationService authorizationService,
                                     final ModelDao<T> resourceDao,
                                     final ResourceNameValidatorFactory resourceNameValidatorFactory,
                                     final ProtoMapper<T, Message> protoMapper) {
        this.authorizationService = authorizationService;
        this.resourceDao = resourceDao;
        this.resourceNameValidatorFactory = resourceNameValidatorFactory;
        this.protoMapper = protoMapper;
    }

    @Override
    public void get(GetRequest request, StreamObserver<Message> responseObserver) {
        try {
            // validate name
            String resourceName = request.getName();
            resourceNameValidatorFactory.getResourceNameValidator(
                    Optional.of(ImmutableLinkedListNode.of(NAME_FIELD))).validateName(resourceName);

            // check authorization
            if (!authorizationService.isAuthorized(Action.READ, resourceName)) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                // handle the request
                Optional<Message> resourceOpt = resourceDao.get(resourceName).map(protoMapper::toProto);
                if (resourceOpt.isPresent()) {
                    responseObserver.onNext(resourceOpt.get());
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
