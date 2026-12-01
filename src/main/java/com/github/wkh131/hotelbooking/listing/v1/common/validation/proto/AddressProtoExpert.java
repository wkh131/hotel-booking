package com.github.wkh131.hotelbooking.listing.v1.common.validation.proto;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.google.type.PostalAddress;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Validates and maps addresses.
 */
public class AddressProtoExpert {

    @Component
    public static class AddressProtoValidatorFactory implements ProtoValidatorFactory<PostalAddress> {

        @Override
        public ProtoValidator<PostalAddress> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return new AddressProtoValidator(fieldPathOpt);
        }

        private record AddressProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) implements ProtoValidator<PostalAddress> {
            @Override
            public void validate(PostalAddress proto) throws StatusException {
                new AddressProtoMapper().fromProto(proto);
            }
        }
    }

    @Component
    public record AddressProtoMapper() implements ProtoMapper<AddressLocation, PostalAddress> {

        @Override
        public AddressLocation fromProto(PostalAddress proto) {
            String addressLine = Optional.of(proto.getAddressLinesList())
                                         .filter(Predicate.not(List::isEmpty))
                                         .map(List::getFirst)
                                         .orElse("");
            String locality = proto.getLocality();
            String stateProvince = proto.getAdministrativeArea();
            String countryCode = proto.getRegionCode();
            String postalCode = proto.getPostalCode();
            // TODO: add validation
            return new AddressLocation(addressLine, locality, stateProvince, countryCode, postalCode);
        }

        @Override
        public PostalAddress toProto(AddressLocation rModel) {
            String addressLine = rModel.addressLine();
            String locality = rModel.locality();
            String administrativeArea = rModel.stateProvince();
            String regionCode = rModel.countryCode();
            String postalCode = rModel.postalCode();
            return PostalAddress.newBuilder()
                                .addAddressLines(addressLine)
                                .setLocality(locality)
                                .setAdministrativeArea(administrativeArea)
                                .setRegionCode(regionCode)
                                .setPostalCode(postalCode)
                                .build();
        }
    }
}
