package com.github.wkh131.hotelbooking.listing.v1.common.dtoproto;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.contact.GeoLocation;
import com.google.type.LatLng;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Validates and maps coords.
 */
public abstract class CoordsProtoExpert {

    @Component
    public static class CoordsProtoValidatorFactory implements ProtoValidatorFactory<LatLng> {

        @Override
        public ProtoValidator<LatLng> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return new CoordsProtoValidator(fieldPathOpt);
        }

        private record CoordsProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) implements ProtoValidator<LatLng> {
            @Override
            public void validate(LatLng proto) throws StatusException {
                new CoordsProtoMapper().fromProto(proto);
            }
        }
    }

    @Component
    public record CoordsProtoMapper() implements ProtoMapper<GeoLocation, LatLng> {

        @Override
        public GeoLocation fromProto(LatLng proto) {
            return new GeoLocation(proto.getLatitude(), proto.getLongitude());
        }

        @Override
        public LatLng toProto(GeoLocation rModel) {
            return LatLng.newBuilder()
                         .setLatitude(rModel.latitude())
                         .setLongitude(rModel.longitude())
                         .build();
        }
    }
}