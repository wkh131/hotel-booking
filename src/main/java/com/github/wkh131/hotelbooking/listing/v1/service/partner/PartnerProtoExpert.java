package com.github.wkh131.hotelbooking.listing.v1.service.partner;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.github.wkh131.hotelbooking.listing.model.contact.Contact;
import com.github.wkh131.hotelbooking.listing.model.partner.PartnerDto;
import com.github.wkh131.hotelbooking.listing.v1.Partner;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.google.type.PhoneNumber;
import com.google.type.PostalAddress;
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
            ImmutableLinkedListNode<String> extendedFieldPath = fieldPathOpt.map(
                                                                                    f -> f.addFirst(RESOURCE_TYPE_NAME))
                                                                            .orElse(ImmutableLinkedListNode.of(
                                                                                    RESOURCE_TYPE_NAME));
            return new PartnerProtoValidator(extendedFieldPath);
        }

        private record PartnerProtoValidator(ImmutableLinkedListNode<String> fieldPath) implements ProtoValidator<Partner> {

            @Override
            public void validate(Partner proto) throws StatusException {

            }
        }
    }

    @Component
    public record PartnerProtoMapper(ProtoMapper<AddressLocation, PostalAddress> addressProtoMapper,
                                     ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper) implements ProtoMapper<PartnerDto, Partner> {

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