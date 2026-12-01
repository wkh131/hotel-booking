package com.github.wkh131.hotelbooking.listing.v1.service.hotel;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.github.wkh131.hotelbooking.listing.model.contact.Contact;
import com.github.wkh131.hotelbooking.listing.model.contact.GeoLocation;
import com.github.wkh131.hotelbooking.listing.model.hotel.Rating;
import com.github.wkh131.hotelbooking.listing.v1.Hotel;
import com.github.wkh131.hotelbooking.listing.v1.HotelRating;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidator;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ResourceMapper;
import com.google.type.LatLng;
import com.google.type.PhoneNumber;
import com.google.type.PostalAddress;
import io.grpc.StatusException;
import org.springframework.stereotype.Component;

import java.util.Optional;

abstract class HotelProtoExpert {

    static final String RESOURCE_TYPE_NAME = "hotel";

    static final String COLLECTION_NAME = "hotels";

    @Component
    public record HotelProtoValidatorFactory(ProtoValidatorFactory<PostalAddress> addressProtoValidatorFactory,
                                             ProtoValidatorFactory<PhoneNumber> phoneNumberProtoValidatorFactory) implements ProtoValidatorFactory<Hotel> {

        @Override
        public ProtoValidator<Hotel> getProtoValidator(Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            ImmutableLinkedListNode<String> extendedFieldPath = fieldPathOpt.map(
                                                                                    f -> f.addFirst(RESOURCE_TYPE_NAME))
                                                                            .orElse(ImmutableLinkedListNode.of(
                                                                                    RESOURCE_TYPE_NAME));
            return new HotelProtoExpert.HotelProtoValidatorFactory.HotelProtoValidator(extendedFieldPath);
        }

        private record HotelProtoValidator(ImmutableLinkedListNode<String> fieldPath) implements ProtoValidator<Hotel> {

            @Override
            public void validate(Hotel proto) throws StatusException {

            }
        }
    }

    @Component
    public record HotelProtoMapper(ProtoMapper<AddressLocation, PostalAddress> addressProtoMapper,
                                   ProtoMapper<GeoLocation, LatLng> coordsProtoMapper,
                                   ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper,
                                   ProtoMapper<Rating, HotelRating> ratingsProtoMapper) implements ResourceMapper<com.github.wkh131.hotelbooking.listing.model.hotel.Hotel, Hotel> {

        @Override
        public com.github.wkh131.hotelbooking.listing.model.hotel.Hotel fromProto(Hotel proto) {
            String resourceName = proto.getName();
            String partnerResourceName = proto.getName();
            String title = proto.getTitle();
            AddressLocation address = addressProtoMapper.fromProto(proto.getPostalAddress());
            GeoLocation geoLocation = coordsProtoMapper.fromProto(proto.getLocation());
            // TODO: add email?
            Contact contact = new Contact(phoneNumberProtoMapper.fromProto(proto.getPhoneNumber()), "");
            Rating rating = ratingsProtoMapper.fromProto(proto.getRating());
            return new com.github.wkh131.hotelbooking.listing.model.hotel.Hotel(resourceName,
                    partnerResourceName, title, address, geoLocation, contact, rating);
        }

        @Override
        public Hotel toProto(com.github.wkh131.hotelbooking.listing.model.hotel.Hotel rModel) {
            return Hotel.newBuilder()
                        .setName(rModel.resourceName())
                        .setTitle(rModel.title())
                        .setPostalAddress(addressProtoMapper.toProto(rModel.address()))
                        .setLocation(coordsProtoMapper.toProto(rModel.geoLocation()))
                        .setPhoneNumber(phoneNumberProtoMapper.toProto(rModel.contact().phoneNumber()))
                        // TODO: need to handle this many to many relationships when it's updated
                        //.setAmenities()
                        .setRating(ratingsProtoMapper.toProto(rModel.rating()))
                        .build();
        }

        @Override
        public Hotel withName(Hotel proto, String name) {
            return proto.newBuilderForType().setName(name).build();
        }
    }
}
