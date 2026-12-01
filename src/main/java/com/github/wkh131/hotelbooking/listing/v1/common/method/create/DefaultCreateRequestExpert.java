package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ResourceMapper;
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

    private final ResourceMapper<T, Message> resourceMapper;

    public DefaultCreateRequestExpert(final ResourceNameValidatorFactory resourceNameValidatorFactory,
                                      final ResourceNameResolver resourceNameResolver,
                                      final ProtoValidatorFactory<Message> protoValidatorFactory,
                                      final ResourceMapper<T, Message> resourceMapper) {
        this.resourceNameValidatorFactory = resourceNameValidatorFactory;
        this.resourceNameResolver = resourceNameResolver;
        this.protoValidatorFactory = protoValidatorFactory;
        this.resourceMapper = resourceMapper;
    }

    @Override
    public void validate(CreateRequest<Message> request) throws StatusException {
        final Message message = request.getResource().get();
        if (message == null) {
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
        final Message messageWithName = getMessageWithName(request);
        protoValidator.validate(messageWithName);
    }

    @Override
    public T fromRequest(CreateRequest<Message> request) {
        final Message messageWithName = getMessageWithName(request);
        return resourceMapper.fromProto(messageWithName);
    }

    private Message getMessageWithName(CreateRequest<Message> request) {
        final String resourceName = resourceNameResolver.resolveName(request.getParentNameOpt(),
                request.getId());
        final Message messageWithName = resourceMapper.withName(request.getResource().get(), resourceName);
        return messageWithName;
    }
}
