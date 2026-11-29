package com.github.wkh131.hotelbooking.listing.v1;

import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.github.wkh131.hotelbooking.listing.model.contact.Contact;
import com.github.wkh131.hotelbooking.listing.v1.common.ModelDao;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.DefaultCreateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DefaultDeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.DefaultGetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.GetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.DefaultUpdateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.request.Resource;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.DefaultResourceNameExpert;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ResourceNameExpert;
import com.google.type.PhoneNumber;
import com.google.type.PostalAddress;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;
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

    ProtoMapper<AddressLocation, PostalAddress> addressProtoMapper;

    ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper;

    @Autowired
    public PartnerServiceGrpc(final AuthorizationService authorizationService,
                              final ModelDao<com.github.wkh131.hotelbooking.listing.model.partner.Partner> partnerDao,
                              ProtoMapper<AddressLocation, PostalAddress> addressProtoMapper,
                              ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper) {
        DefaultPartnerProtoMapper partnerProtoMapper = new DefaultPartnerProtoMapper();
        ResourceNameExpert resourceNameExpert = new DefaultResourceNameExpert(COLLECTION_NAME);
        this.getResourceService = new DefaultGetResourceService<>(authorizationService, partnerDao,
                resourceNameExpert, partnerProtoMapper);
        this.createResourceService = new DefaultCreateResourceService<>(authorizationService, partnerDao,
                resourceNameExpert, partnerProtoMapper);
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
            public String getFieldName() {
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

    public void updatePartner(UpdatePartnerRequest request, StreamObserver<Partner> responseObserver) {
        updateResourceService.update(new UpdateRequest<Partner>() {
            @Override
            public String getFieldName() {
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

    public void deletePartner(DeletePartnerRequest request,
                              StreamObserver<com.google.protobuf.Empty> responseObserver) {
        deleteResourceService.delete(request::getName, responseObserver);
    }

    private class DefaultPartnerProtoMapper implements ProtoMapper<com.github.wkh131.hotelbooking.listing.model.partner.Partner, Partner> {

        @Override
        public com.github.wkh131.hotelbooking.listing.model.partner.Partner fromProto(Partner proto,
                                                                                      ImmutableLinkedListNode<String> path) throws StatusException {
            String resourceName = proto.getName();
            String title = proto.getTitle();

            String phoneNumber = proto.getPhoneNumber().toString();
            String emailAddress = proto.getEmailAddress();
            AddressLocation location = addressProtoMapper.fromProto(proto.getPostalAddress(),
                    new ImmutableLinkedListNode<>(path, RESOURCE_FIELD_NAME));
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
