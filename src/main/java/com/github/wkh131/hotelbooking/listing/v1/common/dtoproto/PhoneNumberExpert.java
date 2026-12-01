package com.github.wkh131.hotelbooking.listing.v1.common.dtoproto;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.google.type.PhoneNumber;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Validates and maps phone numbers.
 */
public abstract class PhoneNumberExpert {

    @Component
    public static class PhoneNumberProtoValidatorFactory implements ProtoValidatorFactory<PhoneNumber> {

        @Override
        public ProtoValidator<PhoneNumber> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return new PhoneNumberProtoValidator(fieldPathOpt);
        }

        private record PhoneNumberProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) implements ProtoValidator<PhoneNumber> {
            @Override
            public void validate(PhoneNumber proto) throws StatusException {
                new PhoneNumberProtoMapper().fromProto(proto);
            }
        }
    }

    @Component
    public record PhoneNumberProtoMapper() implements ProtoMapper<String, PhoneNumber> {

        @Override
        public String fromProto(PhoneNumber proto) {
            // TODO: currently leaves the db to fail if size is not constrained.
            return proto.getE164Number();
        }

        @Override
        public PhoneNumber toProto(String rModel) {
            return PhoneNumber.newBuilder().setE164Number(rModel).build();
        }
    }
}
