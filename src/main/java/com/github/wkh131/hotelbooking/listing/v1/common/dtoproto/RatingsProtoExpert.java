package com.github.wkh131.hotelbooking.listing.v1.common.dtoproto;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.hotel.Rating;
import com.github.wkh131.hotelbooking.listing.v1.HotelRating;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Validates and maps coords.
 */
public abstract class RatingsProtoExpert {

    @Component
    public static class RatingsProtoValidatorFactory implements ProtoValidatorFactory<HotelRating> {

        @Override
        public ProtoValidator<HotelRating> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return new RatingsProtoValidator(fieldPathOpt);
        }

        private record RatingsProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) implements ProtoValidator<HotelRating> {
            @Override
            public void validate(HotelRating proto) throws StatusException {
                new RatingsProtoMapper().fromProto(proto);
            }
        }
    }

    @Component
    public record RatingsProtoMapper() implements ProtoMapper<Rating, HotelRating> {

        @Override
        public Rating fromProto(HotelRating proto) {
            // TODO: add validation
            return new Rating(0.0, 0.0);
        }

        @Override
        public HotelRating toProto(Rating rModel) {
            return HotelRating.newBuilder().build();
        }
    }
}