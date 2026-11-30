package com.github.wkh131.hotelbooking.listing.v1.common.validation.proto;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.google.type.PostalAddress;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Validates and maps addresses.
 */
@Component
public class AddressProtoMapper implements ProtoMapper<AddressLocation, PostalAddress> {

    @Override
    public AddressLocation fromProto(PostalAddress proto,
                                     Optional<ImmutableLinkedListNode<String>> fieldPathOpt) throws StatusException {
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
