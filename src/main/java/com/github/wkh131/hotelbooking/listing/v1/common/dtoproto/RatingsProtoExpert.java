package com.github.wkh131.hotelbooking.listing.v1.common.dtoproto;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.hotel.RatingDto;
import com.github.wkh131.hotelbooking.listing.v1.HotelRating;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Validates and maps coords.
 */
public abstract class RatingsProtoExpert {

    static final String RESOURCE_TYPE_NAME = "rating";

    @Component
    public static class RatingsProtoValidatorFactory implements ProtoValidatorFactory<HotelRating> {

        @Override
        public ProtoValidator<HotelRating> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return new RatingsProtoValidator(fieldPathOpt);
        }

        private record RatingsProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) implements ProtoValidator<HotelRating> {
            @Override
            public void validate(HotelRating proto) throws StatusException {
                // TODO: add validation
                //  can we just ensure that the name is required here
            }
        }
    }

    @Component
    public record RatingsProtoMapper() implements ResourceMapper<RatingDto, HotelRating> {

        @Override
        public RatingDto fromProto(HotelRating proto) {
            return new RatingDto(proto.getName(), proto.getRating(), proto.getOutOf());
        }

        @Override
        public HotelRating toProto(RatingDto rModel) {
            return HotelRating.newBuilder()
                              .setName(rModel.resourceName())
                              .setRating(rModel.value())
                              .setOutOf(rModel.outOf())
                              .build();
        }

        @Override
        public HotelRating withName(HotelRating proto, String name) {
            return proto.newBuilderForType().setName(name).build();
        }
    }
}