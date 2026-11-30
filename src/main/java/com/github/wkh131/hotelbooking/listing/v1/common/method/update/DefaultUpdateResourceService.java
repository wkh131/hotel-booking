package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.Action;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.request.Resource;
import com.github.wkh131.hotelbooking.listing.v1.common.request.UpdateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ValidationUtils;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.name.ResourceNameExpert;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.proto.ProtoMapper;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;

import java.util.Optional;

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
            ValidationUtils.validateResourceRequest(request);

            Resource<R> resource = request.getResource();
            Optional<ImmutableLinkedListNode<String>> fieldPathOpt = Optional.of(
                    ImmutableLinkedListNode.of(request.getResourceFieldName()));

            // validate resource name
            resourceNameExpert.validateResourceName(resource.getName(), fieldPathOpt);

            // check authorization
            if (!authorizationService.isAuthorized(Action.MODIFY, resource.getName())) {
                responseObserver.onError(Status.PERMISSION_DENIED.asRuntimeException());
            } else {
                // validates and translates the protobuf message
                M rModel = protoMapper.fromProto(resource.get(), fieldPathOpt);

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
