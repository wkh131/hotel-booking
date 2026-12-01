package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameResolver;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

/**
 * Default implementation of {@link CreateResourceService}.
 * @param <T> the domain model object type corresponding to the resource.
 * @param <Message> the resource message type.
 */
public class DefaultCreateResourceService<T, Message> implements CreateResourceService<Message> {

    private final AuthorizationService authorizationService;

    private final ModelDao<T> resourceDao;

    private final CreateRequestValidator<Message> requestValidator;

    private final CreateRequestMapper<T, Message> requestMapper;

    private final ResourceNameResolver resourceNameResolver;

    private final ProtoMapper<T, Message> protoMapper;

    public DefaultCreateResourceService(final AuthorizationService authorizationService,
                                        final ModelDao<T> resourceDao,
                                        final CreateRequestValidator<Message> requestValidator,
                                        final CreateRequestMapper<T, Message> requestMapper,
                                        final ResourceNameResolver resourceNameResolver,
                                        final ProtoMapper<T, Message> protoMapper) {
        this.authorizationService = authorizationService;
        this.resourceDao = resourceDao;
        this.requestValidator = requestValidator;
        this.requestMapper = requestMapper;
        this.resourceNameResolver = resourceNameResolver;
        this.protoMapper = protoMapper;
    }

    @Override
    public void create(CreateRequest<Message> request, StreamObserver<Message> responseObserver) {
        try {
            requestValidator.validate(request);

            final String resourceName = resourceNameResolver.resolveName(request.getParentNameOpt(),
                    request.getId());

            if (!authorizationService.isAuthorized(Action.MODIFY, resourceName)) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                final T rT = requestMapper.fromRequest(request);
                if (resourceDao.create(rT)) {
                    responseObserver.onNext(protoMapper.toProto(rT));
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
