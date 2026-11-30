package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.request.CreateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.name.ResourceNameResolver;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

/**
 * Default implementation of {@link CreateResourceService}.
 * @param <Model> the domain model object type corresponding to the resource.
 * @param <Proto> the resource message type.
 */
public class DefaultCreateResourceService<Model, Proto> implements CreateResourceService<Proto> {

    private final AuthorizationService authorizationService;

    private final ModelDao<Model> resourceDao;

    private final CreateRequestValidator<Proto> requestValidator;

    private final ResourceNameResolver resourceNameResolver;

    private final CreateRequestMapper<Model, Proto> requestMapper;

    private final ProtoMapper<Model, Proto> protoMapper;

    public DefaultCreateResourceService(final AuthorizationService authorizationService,
                                        final ModelDao<Model> resourceDao,
                                        final CreateRequestValidator<Proto> requestValidator,
                                        final ResourceNameResolver resourceNameResolver,
                                        final CreateRequestMapper<Model, Proto> requestMapper,
                                        final ProtoMapper<Model, Proto> protoMapper) {
        this.authorizationService = authorizationService;
        this.resourceDao = resourceDao;
        this.requestValidator = requestValidator;
        this.resourceNameResolver = resourceNameResolver;
        this.requestMapper = requestMapper;
        this.protoMapper = protoMapper;
    }

    @Override
    public void create(CreateRequest<Proto> request, StreamObserver<Proto> responseObserver) {
        try {
            requestValidator.validate(request);
            //            // ensure resource field is set
            //            ValidationUtils.validateResourceRequest(request);
            //
            //            // validate resource id
            //            resourceNameExpert.validateResourceId(request.getId(),
            //                    ImmutableLinkedListNode.of(request.getIdFieldName()));
            //
            //            // validate parent resource name if not top level resource
            //            if (request.getParentNameOpt().isPresent()) {
            //                resourceNameExpert.validateParentResourceName(request.getParentNameOpt().get(),
            //                        Optional.empty());
            //            }
            //
            //            String resourceName = resourceNameExpert.makeName(request.getParentNameOpt(),
            //            request.getId());
            final String resourceName = resourceNameResolver.resolveName(request.getParentNameOpt(),
                    request.getId());
            if (!authorizationService.isAuthorized(Action.MODIFY, resourceName)) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                final Model rModel = requestMapper.fromRequest(request);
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
