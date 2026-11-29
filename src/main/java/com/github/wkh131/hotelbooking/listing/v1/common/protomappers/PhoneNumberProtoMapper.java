package com.github.wkh131.hotelbooking.listing.v1.common.protomappers;

import com.github.wkh131.hotelbooking.listing.v1.common.validation.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.ProtoMapper;
import com.google.type.PhoneNumber;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

// TODO: add validation
@Component
public class PhoneNumberProtoMapper implements ProtoMapper<String, PhoneNumber> {
    @Override
    public String fromProto(PhoneNumber proto, ImmutableLinkedListNode fieldPath) throws StatusException {
        return "";
    }

    @Override
    public PhoneNumber toProto(String rModel) {
        return null;
    }
}
