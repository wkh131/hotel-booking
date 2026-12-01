package com.github.wkh131.hotelbooking.listing.v1.service.room.override;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.room.override.RoomTypeOverrideDto;
import com.github.wkh131.hotelbooking.listing.v1.RoomTypeOverride;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ResourceMapper;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

abstract class RoomTypeOverrideProtoExpert {

    static final String RESOURCE_TYPE_NAME = "roomTypeOverride";

    static final String COLLECTION_NAME = "roomTypeOverrides";

    @Component
    public static class RoomTypeOverrideProtoValidatorFactory implements ProtoValidatorFactory<RoomTypeOverride> {

        @Override
        public ProtoValidator<RoomTypeOverride> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return new RoomTypeOverrideProtoExpert.RoomTypeOverrideProtoValidatorFactory.RoomTypeOverrideProtoValidator();
        }

        private record RoomTypeOverrideProtoValidator() implements ProtoValidator<RoomTypeOverride> {
            @Override
            public void validate(RoomTypeOverride proto) throws StatusException {

            }
        }
    }

    @Component
    public static class RoomTypeOverrideProtoMapper implements ResourceMapper<RoomTypeOverrideDto,
            RoomTypeOverride> {

        @Override
        public RoomTypeOverrideDto fromProto(RoomTypeOverride proto) {
            return null;
        }

        @Override
        public RoomTypeOverride toProto(RoomTypeOverrideDto rModel) {
            return null;
        }

        @Override
        public RoomTypeOverride withName(RoomTypeOverride proto, String name) {
            return proto.newBuilderForType().setName(name).build();
        }
    }
}
