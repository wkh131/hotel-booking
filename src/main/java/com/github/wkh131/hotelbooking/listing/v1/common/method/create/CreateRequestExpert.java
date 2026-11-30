package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.v1.common.request.CreateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.name.ResourceNameResolver;
import io.grpc.StatusException;

public abstract class CreateRequestExpert<M, R> implements CreateRequestValidator<R>, CreateRequestMapper<M
        , R> {

    private final ResourceNameValidator resourceNameValidator;

    private final ResourceNameResolver resourceNameResolver;

    private final ProtoMapper<M, R> protoMapper;

    private final ProtoValidator<R> protoValidator;

    public CreateRequestExpert(final ResourceNameValidator resourceNameValidator,
                               final ResourceNameResolver resourceNameResolver,
                               final ProtoValidator<R> protoValidator,
                               final ProtoMapper<M, R> protoMapper) {
        this.resourceNameValidator = resourceNameValidator;
        this.resourceNameResolver = resourceNameResolver;
        this.protoValidator = protoValidator;
        this.protoMapper = protoMapper;
    }

    @Override
    public void validate(CreateRequest<R> request) throws StatusException {
        // TODO: will also need to validate the name
        // validate the resource id is expected -> resourceIdValidator, can just be resourseNameValidator
        resourceNameValidator.validateResourceId(request.getId());
        // validate the resource name is expected
        String resourceName = resourceNameResolver.resolveName(request.getParentNameOpt(), request.getId());
        resourceNameValidator.validateName(resourceName); // make sure it matches pattern
        // validate the fields in the proto -> this has to be the resourceValidator? or protoValidator
        protoValidator.validate(request.getResource().get());
    }

    @Override
    public M fromRequest(CreateRequest<R> request) {
        String resourceName = resourceNameResolver.resolveName(request.getParentNameOpt(), request.getId());
        // will need to map the correct name, since proto mapper is expert in proto mapping
        return withName(resourceName, protoMapper.fromProto(request.getResource().get()));
    }

    public abstract M withName(String name, M proto);
}
