package com.github.wkh131.hotelbooking.listing.v1.common.validation.proto;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.google.type.PhoneNumber;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Validates and maps phone numbers.
 */
@Component
public class PhoneNumberProtoMapper implements ProtoMapper<String, PhoneNumber> {
    @Override
    public String fromProto(PhoneNumber proto,
                            Optional<ImmutableLinkedListNode<String>> fieldPathOpt) throws StatusException {
        // TODO: currently leaves the db to fail if size is not constrained.
        return proto.getE164Number();
    }

    @Override
    public PhoneNumber toProto(String rModel) {
        return PhoneNumber.newBuilder().setE164Number(rModel).build();
    }
}
