package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.ModelDao;
import com.github.wkh131.hotelbooking.listing.v1.common.request.Resource;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ResourceNameExpert;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

public class DefaultUpdateResourceService<M, R> implements UpdateResourceService<R> {

    private final AuthorizationService authorizationService;

    private final ModelDao<M> resourceDao;

    private final ResourceNameExpert resourceNameExpert;

    private final ProtoMapper<M, R> protoMapper;

    public DefaultUpdateResourceService(final AuthorizationService authorizationService,
                                        final ModelDao<M> resourceDao,
                                        final ResourceNameExpert resourceNameExpert,
                                        final ProtoMapper<M, R> protoMapper) {
        this.authorizationService = authorizationService;
        this.resourceDao = resourceDao;
        this.resourceNameExpert = resourceNameExpert;
        this.protoMapper = protoMapper;
    }

    @Override
    public void update(UpdateRequest<R> request, StreamObserver<R> responseObserver) {
        try {
            // ensure resource field is set
            if (request.getResource() == null) {
                String msg = String.format("%s is required", request.getFieldName());
                throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
            }

            Resource<R> resource = request.getResource();

            // validate resource name
            ImmutableLinkedListNode<String> parent = ImmutableLinkedListNode.of(request.getFieldName());
            resourceNameExpert.validateResourceName(resource.getName(), parent);

            // check authorization
            if (!authorizationService.isAuthorized(Action.MODIFY, resource.getName())) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                // validates and translates the protobuf message
                M rModel = protoMapper.fromProto(resource.get(), parent);

                // TODO: THIS CAN TOUCH MULTIPLE TABLES RIGHT? DAO CAN AFFECT MULTIPLE TABLES OR IS IT
                //  USUALLY FOR ONE TABLE?
                // handle the update
                if (resourceDao.update(rModel)) {
                    responseObserver.onNext(protoMapper.toProto(rModel));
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
