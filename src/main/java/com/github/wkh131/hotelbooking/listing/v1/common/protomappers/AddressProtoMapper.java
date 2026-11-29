package com.github.wkh131.hotelbooking.listing.v1.common.protomappers;

import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ProtoMapper;
import com.google.type.PostalAddress;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

@Component
public class AddressProtoMapper implements ProtoMapper<AddressLocation, PostalAddress> {

    @Override
    public AddressLocation fromProto(PostalAddress proto,
                                     ImmutableLinkedListNode fieldPath) throws StatusException {
        String addressLine = proto.getAddressLines(0);
        String locality = proto.getLocality();
        String stateProvince = proto.getAdministrativeArea();
        String countryCode = proto.getRegionCode();
        String postalCode = proto.getPostalCode();
        return null;
    }

    @Override
    public PostalAddress toProto(AddressLocation rModel) {
        String addressLine = rModel.addressLine();
        String locality = rModel.locality();
        String administrativeArea = rModel.stateProvince();
        String regionCode = rModel.countryCode();
        String postalCode = rModel.postalCode();
        PostalAddress.newBuilder()
                     .addAddressLines(addressLine)
                     .setLocality(locality)
                     .setAdministrativeArea(administrativeArea)
                     .setRegionCode(regionCode)
                     .setPostalCode(postalCode)
                     .build();
        return null;
    }
}
