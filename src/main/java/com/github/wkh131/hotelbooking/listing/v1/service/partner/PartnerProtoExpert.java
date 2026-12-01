package com.github.wkh131.hotelbooking.listing.v1.service.partner;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.github.wkh131.hotelbooking.listing.model.contact.Contact;
import com.github.wkh131.hotelbooking.listing.model.partner.PartnerDto;
import com.github.wkh131.hotelbooking.listing.v1.Partner;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ResourceMapper;
import com.google.type.PhoneNumber;
import com.google.type.PostalAddress;
import io.grpc.Status;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

abstract class PartnerProtoExpert {

    static final String RESOURCE_TYPE_NAME = "partner";

    static final String COLLECTION_NAME = "partners";

    @Component
    public record PartnerProtoValidatorFactory(ProtoValidatorFactory<PostalAddress> addressProtoValidatorFactory,
                                               ProtoValidatorFactory<PhoneNumber> phoneNumberProtoValidatorFactory) implements ProtoValidatorFactory<Partner> {
        @Override
        public ProtoValidator<Partner> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return new PartnerProtoValidator(addressProtoValidatorFactory, phoneNumberProtoValidatorFactory,
                    fieldPathOpt.map(f -> f.addFirst(RESOURCE_TYPE_NAME))
                                .orElse(ImmutableLinkedListNode.of(RESOURCE_TYPE_NAME)));
        }

        private record PartnerProtoValidator(ProtoValidatorFactory<PostalAddress> addressProtoValidatorFactory,
                                             ProtoValidatorFactory<PhoneNumber> phoneNumberProtoValidatorFactory,
                                             ImmutableLinkedListNode<String> fieldPath) implements ProtoValidator<Partner> {
            @Override
            public void validate(Partner proto) throws StatusException {
                if (proto.getName().isEmpty()) {
                    throw Status.INVALID_ARGUMENT.withDescription("name is required").asException();
                }
                // TODO: does title need to be set? no it's okay
                String title = proto.getTitle();
                addressProtoValidatorFactory.getProtoValidator(Optional.of(fieldPath))
                                            .validate(proto.getPostalAddress());
                phoneNumberProtoValidatorFactory.getProtoValidator(Optional.of(fieldPath))
                                                .validate(proto.getPhoneNumber());
                String emailAddress = proto.getEmailAddress();
            }
        }
    }

    @Component
    public record PartnerProtoMapper(ProtoMapper<AddressLocation, PostalAddress> addressProtoMapper,
                                     ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper) implements ResourceMapper<PartnerDto, Partner> {

        @Override
        public PartnerDto fromProto(Partner proto) {
            String resourceName = proto.getName();
            String title = proto.getTitle();
            AddressLocation location = addressProtoMapper.fromProto(proto.getPostalAddress());
            String phoneNumber = phoneNumberProtoMapper.fromProto(proto.getPhoneNumber());
            String emailAddress = proto.getEmailAddress();
            Contact contact = new Contact(phoneNumber, emailAddress);
            return new PartnerDto(resourceName, title, location, contact);
        }

        @Override
        public Partner toProto(PartnerDto rModel) {
            return Partner.newBuilder()
                          .setName(rModel.resourceName())
                          .setTitle(rModel.title())
                          .setPostalAddress(addressProtoMapper.toProto(rModel.location()))
                          .setPhoneNumber(phoneNumberProtoMapper.toProto(rModel.contact().phoneNumber()))
                          .setEmailAddress(rModel.contact().emailAddress())
                          .build();
        }

        @Override
        public Partner withName(Partner proto, String name) {
            return proto.newBuilderForType().setName(name).build();
        }
    }
}