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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

public abstract class PartnerProtoExpert {

    static final String RESOURCE_TYPE_NAME = "partner";

    static final String COLLECTION_NAME = "partners";

    @Component
    public static class PartnerProtoValidatorFactory implements ProtoValidatorFactory<Partner> {

        private final ProtoValidatorFactory<PostalAddress> addressProtoValidatorFactory;

        private final ProtoValidatorFactory<PhoneNumber> phoneNumberProtoValidatorFactory;

        public PartnerProtoValidatorFactory(final ProtoValidatorFactory<PostalAddress> addressProtoValidatorFactory,
                                            final ProtoValidatorFactory<PhoneNumber> phoneNumberProtoValidatorFactory) {
            this.addressProtoValidatorFactory = addressProtoValidatorFactory;
            this.phoneNumberProtoValidatorFactory = phoneNumberProtoValidatorFactory;
        }

        @Override
        public ProtoValidator<Partner> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            ImmutableLinkedListNode<String> extendedFieldPath = fieldPathOpt.map(
                                                                                    f -> f.addFirst(RESOURCE_TYPE_NAME))
                                                                            .orElse(ImmutableLinkedListNode.of(
                                                                                    RESOURCE_TYPE_NAME));
            return new PartnerProtoExpert(extendedFieldPath, addressProtoValidatorFactory,
                    phoneNumberProtoValidatorFactory);
        }

        private record PartnerProtoValidator(ImmutableLinkedListNode<String> fieldPath) implements ProtoValidator<Partner> {

            @Override
            public void validate(Partner proto) throws StatusException {

            }
        }
    }

    @Component
    public static class PartnerProtoMapper implements ProtoMapper<PartnerDto, Partner> {

        private final ProtoMapper<AddressLocation, PostalAddress> addressProtoMapper;

        private final ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper;

        @Autowired
        public PartnerProtoMapper(final ProtoMapper<AddressLocation, PostalAddress> addressProtoMapper,
                                  final ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper) {
            this.addressProtoMapper = addressProtoMapper;
            this.phoneNumberProtoMapper = phoneNumberProtoMapper;
        }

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