package com.github.wkh131.hotelbooking.listing.v1.common.method.delete;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameValidatorFactory;
import com.google.protobuf.Empty;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

import java.util.Optional;

public class DefaultDeleteResourceService<T> implements DeleteResourceService {

    private static final String NAME_FIELD = "name";

    private final AuthorizationService authorizationService;

    private final ModelDao<T> resourceDao;

    private final ResourceNameValidatorFactory resourceNameValidatorFactory;

    public DefaultDeleteResourceService(final AuthorizationService authorizationService,
                                        final ModelDao<T> resourceDao,
                                        final ResourceNameValidatorFactory resourceNameValidatorFactory) {
        this.authorizationService = authorizationService;
        this.resourceDao = resourceDao;
        this.resourceNameValidatorFactory = resourceNameValidatorFactory;
    }

    @Override
    public void delete(DeleteRequest request, StreamObserver<Empty> responseObserver) {
        try {
            String resourceName = request.getName();

            // validate name
            resourceNameValidatorFactory.getResourceNameValidator(
                    Optional.of(ImmutableLinkedListNode.of(NAME_FIELD))).validateName(resourceName);

            // check authorization
            if (!authorizationService.isAuthorized(Action.MODIFY, resourceName)) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                // handle the request
                if (resourceDao.delete(resourceName)) {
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
