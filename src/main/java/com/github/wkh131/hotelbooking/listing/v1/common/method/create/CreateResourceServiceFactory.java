package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.DtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameExpert;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameResolver;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameValidatorFactory;
import org.springframework.stereotype.Component;

@Component
public record CreateResourceServiceFactory<T, Message>(AuthorizationService authorizationService,
                                                       ResourceNameValidatorFactory resourceNameValidatorFactory) {

    public CreateResourceService<Message> getCreateResourceService(String collectionName,
                                                                   ModelDao<T> modelDao,
                                                                   ProtoValidatorFactory<Message> protoValidatorFactory,
                                                                   ProtoMapper<T, Message> protoMapper,
                                                                   DtoMapper<T> dtoMapper) {
        ResourceNameResolver resourceNameResolver = new ResourceNameExpert.DefaultResourceNameResolver(
                collectionName);
        DefaultCreateRequestExpert<T, Message> defaultCreateRequestExpert = new DefaultCreateRequestExpert<>(
                resourceNameValidatorFactory, resourceNameResolver, protoValidatorFactory, dtoMapper,
                protoMapper);
        return new DefaultCreateResourceService<>(authorizationService, modelDao, defaultCreateRequestExpert,
                defaultCreateRequestExpert, resourceNameResolver, protoMapper);
    }
}
