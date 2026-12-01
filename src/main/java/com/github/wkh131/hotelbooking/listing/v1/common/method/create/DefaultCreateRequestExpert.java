package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.DtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameResolver;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameValidatorFactory;
import io.grpc.Status;
import io.grpc.StatusException;

import java.util.Optional;

class DefaultCreateRequestExpert<T, Message> implements CreateRequestValidator<Message>,
        CreateRequestMapper<T, Message> {

    private static final String PARENT_NAME_FIELD = "parent";

    private final ResourceNameValidatorFactory resourceNameValidatorFactory;

    private final ResourceNameResolver resourceNameResolver;

    private final ProtoValidatorFactory<Message> protoValidatorFactory;

    private final DtoMapper<T> dtoMapper;

    private final ProtoMapper<T, Message> protoMapper;

    public DefaultCreateRequestExpert(final ResourceNameValidatorFactory resourceNameValidatorFactory,
                                      final ResourceNameResolver resourceNameResolver,
                                      final ProtoValidatorFactory<Message> protoValidatorFactory,
                                      final DtoMapper<T> dtoMapper,
                                      final ProtoMapper<T, Message> protoMapper) {
        this.resourceNameValidatorFactory = resourceNameValidatorFactory;
        this.resourceNameResolver = resourceNameResolver;
        this.protoValidatorFactory = protoValidatorFactory;
        this.dtoMapper = dtoMapper;
        this.protoMapper = protoMapper;
    }

    @Override
    public void validate(CreateRequest<Message> request) throws StatusException {
        if (request.getResource().get() == null) {
            String msg = String.format("%s is required", request.getResourceFieldName());
            throw Status.INVALID_ARGUMENT.withDescription(msg).asException();
        }

        // validate parent resource name if not top level resource
        if (request.getParentNameOpt().isPresent()) {
            ResourceNameValidator parentNameValidator = resourceNameValidatorFactory.getResourceNameValidator(
                    Optional.of(ImmutableLinkedListNode.of(PARENT_NAME_FIELD)));
            parentNameValidator.validateName(request.getParentNameOpt().get());
        }

        // validate the resource id is expected
        ResourceNameValidator resourceNameValidator = resourceNameValidatorFactory.getResourceNameValidator(
                Optional.of(ImmutableLinkedListNode.of(request.getIdFieldName())));
        resourceNameValidator.validateResourceId(request.getId());

        // validate the fields in the proto
        ProtoValidator<Message> protoValidator = protoValidatorFactory.getProtoValidator(
                Optional.of(ImmutableLinkedListNode.of(request.getResourceFieldName())));
        protoValidator.validate(request.getResource().get());
    }

    @Override
    public T fromRequest(CreateRequest<Message> request) {
        String resourceName = resourceNameResolver.resolveName(request.getParentNameOpt(), request.getId());
        return dtoMapper.withName(protoMapper.fromProto(request.getResource().get()), resourceName);
    }
}
