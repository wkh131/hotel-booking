package com.github.wkh131.hotelbooking.listing.v1.service.room.type;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.v1.RoomType;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ResourceMapper;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

abstract class RoomTypeProtoExpert {

    static final String RESOURCE_TYPE_NAME = "roomType";

    static final String COLLECTION_NAME = "roomTypes";

    @Component
    public static class RoomTypeProtoValidatorFactory implements ProtoValidatorFactory<RoomType> {

        @Override
        public ProtoValidator<RoomType> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return new RoomTypeProtoValidator();
        }

        private record RoomTypeProtoValidator() implements ProtoValidator<RoomType> {
            @Override
            public void validate(RoomType proto) throws StatusException {

            }
        }
    }

    @Component
    public static class RoomTypeProtoMapper implements ResourceMapper<com.github.wkh131.hotelbooking.listing.model.room.type.RoomType, RoomType> {

        @Override
        public com.github.wkh131.hotelbooking.listing.model.room.type.RoomType fromProto(RoomType proto) {
            return null;
        }

        @Override
        public RoomType toProto(com.github.wkh131.hotelbooking.listing.model.room.type.RoomType rModel) {
            return null;
        }

        @Override
        public RoomType withName(RoomType proto, String name) {
            return proto.newBuilderForType().setName(name).build();
        }
    }
}
