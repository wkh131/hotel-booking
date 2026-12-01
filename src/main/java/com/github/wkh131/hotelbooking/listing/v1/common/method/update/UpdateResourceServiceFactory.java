package com.github.wkh131.hotelbooking.listing.v1.common.method.update;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameValidatorFactory;
import org.springframework.stereotype.Component;

@Component
public record UpdateResourceServiceFactory<T, Message>(AuthorizationService authorizationService,
                                                       ResourceNameValidatorFactory resourceNameValidatorFactory) {

    public UpdateResourceService<Message> getUpdateResourceService(ModelDao<T> modelDao,
                                                                   ProtoMapper<T, Message> protoMapper) {
        UpdateRequestExpert<T, Message> updateRequestExpert = new UpdateRequestExpert<>();
        return new DefaultUpdateResourceService<>(authorizationService, modelDao, updateRequestExpert,
                updateRequestExpert, protoMapper);
    }
}