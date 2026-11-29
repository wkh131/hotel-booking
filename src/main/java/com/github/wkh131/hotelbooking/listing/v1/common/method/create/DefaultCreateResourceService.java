package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.ModelDao;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ResourceNameExpert;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

/**
 * Default implementation of {@link CreateResourceService}.
 * @param <M> the domain model object type corresponding to the resource.
 * @param <R> the resource message type.
 */
public class DefaultCreateResourceService<M, R> implements CreateResourceService<R> {

    private final AuthorizationService authorizationService;

    private final ModelDao<M> resourceDao;

    private final ResourceNameExpert resourceNameExpert;

    private final ProtoMapper<M, R> protoMapper;

    public DefaultCreateResourceService(final AuthorizationService authorizationService,
                                        final ModelDao<M> resourceDao,
                                        final ResourceNameExpert resourceNameExpert,
                                        final ProtoMapper<M, R> protoMapper) {
        this.authorizationService = authorizationService;
        this.resourceDao = resourceDao;
        this.resourceNameExpert = resourceNameExpert;
        this.protoMapper = protoMapper;
    }

    @Override
    public void create(CreateRequest<R> request, StreamObserver<R> responseObserver) {
        try {
            // ensure resource field is set
            if (request.getResource() == null) {
                String msg = String.format("%s is required", request.getFieldName());
                throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
            }

            // validate resource id
            resourceNameExpert.validateResourceId(request.getId());

            // validate parent
            if (request.getParentNameOpt().isPresent()) {
                resourceNameExpert.validateParentResourceName(request.getParentNameOpt().get());
            }

            String resourceName = resourceNameExpert.makeName(request.getParentNameOpt(), request.getId());
            if (!authorizationService.isAuthorized(Action.MODIFY, resourceName)) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                final M rModel = protoMapper.fromProto(request.getResource().get());
                if (resourceDao.create(rModel)) {
                    responseObserver.onNext(protoMapper.toProto(rModel));
                    responseObserver.onCompleted();
                } else {
                    // duplicate encountered
                    // TODO: add exception handling in case of data access issues
                    // what about retry logic?
                    responseObserver.onError(Status.ALREADY_EXISTS.asRuntimeException());
                }
            }
        } catch (StatusException e) {
            responseObserver.onError(e);
        }
    }
}
