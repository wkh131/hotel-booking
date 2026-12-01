package com.github.wkh131.hotelbooking.listing.v1.service.partner;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.model.partner.PartnerDto;
import com.github.wkh131.hotelbooking.listing.v1.CreatePartnerRequest;
import com.github.wkh131.hotelbooking.listing.v1.DeletePartnerRequest;
import com.github.wkh131.hotelbooking.listing.v1.GetPartnerRequest;
import com.github.wkh131.hotelbooking.listing.v1.Partner;
import com.github.wkh131.hotelbooking.listing.v1.UpdatePartnerRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.DtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateRequestExpert;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.DefaultCreateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DefaultDeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.DefaultGetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.GetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.DefaultUpdateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateRequestValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameExpert;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameResolver;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.request.Resource;
import io.grpc.stub.StreamObserver;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

import static com.github.wkh131.hotelbooking.listing.v1.service.partner.PartnerProtoExpert.COLLECTION_NAME;
import static com.github.wkh131.hotelbooking.listing.v1.service.partner.PartnerProtoExpert.RESOURCE_TYPE_NAME;

/**
 * Partner resource related implementation of methods in ListingService.
 */
@Component
public class PartnerServiceGrpc {

    private final GetResourceService<Partner> getResourceService;

    private final CreateResourceService<Partner> createResourceService;

    private final UpdateResourceService<Partner> updateResourceService;

    private final DeleteResourceService deleteResourceService;

    @Autowired
    public PartnerServiceGrpc(final AuthorizationService authorizationService,
                              final ModelDao<PartnerDto> partnerDao,
                              final ProtoValidatorFactory<Partner> partnerProtoValidatorFactory,
                              final ResourceNameValidatorFactory resourceNameValidatorFactory,
                              final ProtoMapper<PartnerDto, Partner> partnerProtoMapper) {
        this.getResourceService = new DefaultGetResourceService<>(authorizationService, partnerDao,
                resourceNameValidatorFactory, partnerProtoMapper);
        ResourceNameResolver resourceNameResolver = new ResourceNameExpert.DefaultResourceNameResolver(
                COLLECTION_NAME);
        CreateRequestExpert<PartnerDto, Partner> createRequestExpert = new CreateRequestExpert<>(
                resourceNameValidatorFactory, resourceNameResolver, partnerProtoValidatorFactory,
                new PartnerDtoMapper(), partnerProtoMapper);
        this.createResourceService = new DefaultCreateResourceService<>(authorizationService, partnerDao,
                createRequestExpert, createRequestExpert, resourceNameResolver, partnerProtoMapper);
        this.updateResourceService = new DefaultUpdateResourceService<>(authorizationService, partnerDao);
        UpdateRequestValidator updateRequestValidator;
        this.deleteResourceService = new DefaultDeleteResourceService<>();
    }

    public void getPartner(GetPartnerRequest request, StreamObserver<Partner> responseObserver) {
        getResourceService.get(request::getName, responseObserver);
    }

    public void createPartner(CreatePartnerRequest request, StreamObserver<Partner> responseObserver) {
        createResourceService.create(new PartnerCreateRequest(request), responseObserver);
    }

    public void updatePartner(@NonNull UpdatePartnerRequest request,
                              StreamObserver<Partner> responseObserver) {
        updateResourceService.update(new PartnerUpdateRequest(request), responseObserver);
    }

    public void deletePartner(DeletePartnerRequest request,
                              StreamObserver<com.google.protobuf.Empty> responseObserver) {
        deleteResourceService.delete(request::getName, responseObserver);
    }

    private record PartnerDtoMapper() implements DtoMapper<PartnerDto> {
        @Override
        public PartnerDto withName(PartnerDto rModel, String name) {
            return rModel;
        }
    }

    private record PartnerCreateRequest(CreatePartnerRequest request) implements CreateRequest<Partner> {
        @Override
        public Optional<String> getParentNameOpt() {
            // no parent node for partners
            return Optional.empty();
        }

        @Override
        public String getId() {
            return request.getPartnerId();
        }

        @Override
        public String getResourceFieldName() {
            return RESOURCE_TYPE_NAME;
        }

        @Override
        public Resource<Partner> getResource() {
            return new Resource<>() {
                @Override
                public String getName() {
                    return request.getPartner().getName();
                }

                @Override
                public Partner get() {
                    return request.getPartner();
                }
            };
        }
    }

    private record PartnerUpdateRequest(UpdatePartnerRequest request) implements UpdateRequest<Partner> {
        @Override
        public String getResourceFieldName() {
            return RESOURCE_TYPE_NAME;
        }

        @Override
        public Resource<Partner> getResource() {
            return new Resource<>() {
                @Override
                public @NonNull String getName() {
                    return request.getPartner().getName();
                }

                @Override
                public Partner get() {
                    return request.getPartner();
                }
            };
        }
    }
}
