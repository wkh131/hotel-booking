package com.github.wkh131.hotelbooking.listing.v1.common.method.create;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ResourceMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameExpert;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameResolver;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameValidatorFactory;
import org.springframework.stereotype.Component;

@Component
public record CreateResourceServiceFactory<T, Message>(AuthorizationService authorizationService,
                                                       ResourceNameValidatorFactory resourceNameValidatorFactory) {

    /**
     * @param collectionName the name of the collection that these resource types go under.
     * @param modelDao data access for the resource.
     * @param protoValidatorFactory validator to validate the messages.
     * @param resourceMapper mapper for mapping between the message and model object.
     * @return a {@link CreateResourceService} for handling resource creation.
     */
    public CreateResourceService<Message> getCreateResourceService(String collectionName,
                                                                   ModelDao<T> modelDao,
                                                                   ProtoValidatorFactory<Message> protoValidatorFactory,
                                                                   ResourceMapper<T, Message> resourceMapper) {
        ResourceNameResolver resourceNameResolver = new ResourceNameExpert.DefaultResourceNameResolver(
                collectionName);
        DefaultCreateRequestExpert<T, Message> defaultCreateRequestExpert = new DefaultCreateRequestExpert<>(
                resourceNameValidatorFactory, resourceNameResolver, protoValidatorFactory, resourceMapper);
        return new DefaultCreateResourceService<>(authorizationService, modelDao, defaultCreateRequestExpert,
                defaultCreateRequestExpert, resourceNameResolver, resourceMapper);
    }
}
