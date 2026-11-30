package com.github.wkh131.hotelbooking.listing.v1;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.github.wkh131.hotelbooking.listing.model.contact.Contact;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateRequestMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateRequestValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.DefaultCreateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DefaultDeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.DefaultGetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.GetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.DefaultUpdateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.request.CreateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.request.Resource;
import com.github.wkh131.hotelbooking.listing.v1.common.request.UpdateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.name.DefaultResourceNameExpert;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.name.ResourceNameExpert;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.name.ResourceNameResolver;
import com.google.type.PhoneNumber;
import com.google.type.PostalAddress;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Partner resource related implementation of methods in ListingService.
 */
@Component
public class PartnerServiceGrpc {

    private static final String RESOURCE_FIELD_NAME = "partner";

    private static final String COLLECTION_NAME = "partners";

    private final GetResourceService<Partner> getResourceService;

    private final CreateResourceService<Partner> createResourceService;

    private final UpdateResourceService<Partner> updateResourceService;

    private final DeleteResourceService deleteResourceService;

    com.github.wkh131.hotelbooking.listing.v1.common.validation.proto.ProtoMapper<AddressLocation,
            PostalAddress> addressProtoMapper;

    com.github.wkh131.hotelbooking.listing.v1.common.validation.proto.ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper;

    @Autowired
    public PartnerServiceGrpc(final AuthorizationService authorizationService,
                              final ModelDao<com.github.wkh131.hotelbooking.listing.model.partner.Partner> partnerDao,
                              com.github.wkh131.hotelbooking.listing.v1.common.validation.proto.ProtoMapper<AddressLocation, PostalAddress> addressProtoMapper,
                              com.github.wkh131.hotelbooking.listing.v1.common.validation.proto.ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper) {
        PartnerProtoMapper partnerProtoMapper = new PartnerProtoMapper();
        ResourceNameExpert resourceNameExpert = new DefaultResourceNameExpert(COLLECTION_NAME);
        this.getResourceService = new DefaultGetResourceService<>(authorizationService, partnerDao,
                resourceNameExpert, partnerProtoMapper);
        CreateRequestValidator<Partner> createRequestValidator;
        ResourceNameResolver resourceNameResolver;
        CreateRequestMapper<com.github.wkh131.hotelbooking.listing.model.partner.Partner, Partner> createRequestMapper;
        ProtoMapper<com.github.wkh131.hotelbooking.listing.model.partner.Partner, Partner> protoMapper;
        this.createResourceService = new DefaultCreateResourceService<>(authorizationService, partnerDao,
                createRequestValidator, resourceNameResolver, createRequestMapper, protoMapper);
        this.updateResourceService = new DefaultUpdateResourceService<>(authorizationService, partnerDao,
                resourceNameExpert, partnerProtoMapper);
        this.deleteResourceService = new DefaultDeleteResourceService<>(authorizationService, partnerDao,
                resourceNameExpert);
        this.addressProtoMapper = addressProtoMapper;
        this.phoneNumberProtoMapper = phoneNumberProtoMapper;
    }

    public void getPartner(GetPartnerRequest request, StreamObserver<Partner> responseObserver) {
        getResourceService.get(request::getName, responseObserver);
    }

    public void createPartner(CreatePartnerRequest request, StreamObserver<Partner> responseObserver) {
        createResourceService.create(new CreateRequest<>() {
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
                return RESOURCE_FIELD_NAME;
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
        }, responseObserver);
    }

    public void updatePartner(@NonNull UpdatePartnerRequest request,
                              StreamObserver<Partner> responseObserver) {
        updateResourceService.update(new UpdateRequest<>() {
            @Override
            public String getResourceFieldName() {
                return RESOURCE_FIELD_NAME;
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
        }, responseObserver);
    }

    public void deletePartner(DeletePartnerRequest request,
                              StreamObserver<com.google.protobuf.Empty> responseObserver) {
        deleteResourceService.delete(request::getName, responseObserver);
    }

    private class PartnerProtoMapper implements com.github.wkh131.hotelbooking.listing.v1.common.validation.proto.ProtoMapper<com.github.wkh131.hotelbooking.listing.model.partner.Partner, Partner> {

        @Override
        public com.github.wkh131.hotelbooking.listing.model.partner.Partner fromProto(Partner proto,
                                                                                      Optional<ImmutableLinkedListNode<String>> fieldPathOpt) throws StatusException {
            fieldPathOpt = fieldPathOpt.map(f -> f.prepend(RESOURCE_FIELD_NAME))
                                       .or(() -> Optional.of(
                                               ImmutableLinkedListNode.of(RESOURCE_FIELD_NAME)));
            String resourceName = proto.getName();
            String title = proto.getTitle();
            AddressLocation location = addressProtoMapper.fromProto(proto.getPostalAddress(), fieldPathOpt);
            String phoneNumber = phoneNumberProtoMapper.fromProto(proto.getPhoneNumber(), fieldPathOpt);
            String emailAddress = proto.getEmailAddress();
            Contact contact = new Contact(phoneNumber, emailAddress);
            return new com.github.wkh131.hotelbooking.listing.model.partner.Partner(resourceName, title,
                    location, contact);
        }

        @Override
        public Partner toProto(com.github.wkh131.hotelbooking.listing.model.partner.Partner rModel) {
            // TODO: does title need to be set? no it's okay
            return Partner.newBuilder()
                          .setName(rModel.resourceName())
                          .setTitle(rModel.title())
                          .setPostalAddress(addressProtoMapper.toProto(rModel.location()))
                          .setPhoneNumber(phoneNumberProtoMapper.toProto(rModel.contact().phoneNumber()))
                          .setEmailAddress(rModel.contact().emailAddress())
                          .build();
        }
    }
}
