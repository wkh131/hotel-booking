package com.github.wkh131.hotelbooking.listing.v1.service;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.github.wkh131.hotelbooking.listing.model.contact.Contact;
import com.github.wkh131.hotelbooking.listing.model.contact.GeoLocation;
import com.github.wkh131.hotelbooking.listing.model.hotel.Rating;
import com.github.wkh131.hotelbooking.listing.v1.CreateHotelRequest;
import com.github.wkh131.hotelbooking.listing.v1.DeleteHotelRequest;
import com.github.wkh131.hotelbooking.listing.v1.GetHotelRequest;
import com.github.wkh131.hotelbooking.listing.v1.Hotel;
import com.github.wkh131.hotelbooking.listing.v1.HotelRating;
import com.github.wkh131.hotelbooking.listing.v1.SearchHotelsRequest;
import com.github.wkh131.hotelbooking.listing.v1.SearchHotelsResponse;
import com.github.wkh131.hotelbooking.listing.v1.UpdateHotelRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.DefaultCreateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DefaultDeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.DefaultGetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.GetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.DefaultUpdateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.request.Resource;
import com.github.wkh131.hotelbooking.listing.v1.common.validation.name.ResourceNameExpertDep;
import com.google.type.LatLng;
import com.google.type.PhoneNumber;
import com.google.type.PostalAddress;
import io.grpc.StatusException;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Hotel resource related implementation of methods in ListingService.
 */
@Component
public class HotelServiceGrpc {

    private static final String RESOURCE_FIELD_NAME = "hotel";

    private static final String COLLECTION_NAME = "hotels";

    private final GetResourceService<Hotel> getResourceService;

    private final CreateResourceService<Hotel> createResourceService;

    private final UpdateResourceService<Hotel> updateResourceService;

    private final DeleteResourceService deleteResourceService;

    ProtoMapper<AddressLocation, PostalAddress> addressProtoMapper;

    ProtoMapper<GeoLocation, LatLng> coordsProtoMapper;

    ProtoMapper<String, PhoneNumber> phoneNumberProtoMapper;

    ProtoMapper<Rating, HotelRating> ratingsProtoMapper;

    @Autowired
    public HotelServiceGrpc(final AuthorizationService authorizationService,
                            final ModelDao<com.github.wkh131.hotelbooking.listing.model.hotel.Hotel> hotelDao) {
        final HotelProtoMapper hotelProtoMapper = new HotelProtoMapper();
        final ResourceNameExpertDep resourceNameExpertDep = new DefaultResourceNameExpert(COLLECTION_NAME);
        this.getResourceService = new DefaultGetResourceService<>(authorizationService, hotelDao,
                resourceNameExpertDep, hotelProtoMapper);
        this.createResourceService = new DefaultCreateResourceService<>(authorizationService, hotelDao,
                resourceNameExpertDep, hotelProtoMapper);
        this.updateResourceService = new DefaultUpdateResourceService<>(authorizationService, hotelDao,
                resourceNameExpertDep, hotelProtoMapper);
        this.deleteResourceService = new DefaultDeleteResourceService<>(authorizationService, hotelDao,
                resourceNameExpertDep);
    }

    public void getHotel(GetHotelRequest request, StreamObserver<Hotel> responseObserver) {
        getResourceService.get(request::getName, responseObserver);
    }

    public void createHotel(CreateHotelRequest request, StreamObserver<Hotel> responseObserver) {
        createResourceService.create(new CreateRequest<>() {
            @Override
            public Optional<String> getParentNameOpt() {
                // no parent node for partners
                return Optional.of(request.getParent());
            }

            @Override
            public String getId() {
                return request.getHotelId();
            }

            @Override
            public String getResourceFieldName() {
                return RESOURCE_FIELD_NAME;
            }

            @Override
            public Resource<Hotel> getResource() {
                return new Resource<>() {
                    @Override
                    public String getName() {
                        return request.getHotel().getName();
                    }

                    @Override
                    public Hotel get() {
                        return request.getHotel();
                    }
                };
            }
        }, responseObserver);
    }

    public void updateHotel(UpdateHotelRequest request, StreamObserver<Hotel> responseObserver) {
        updateResourceService.update(new UpdateRequest<>() {
            @Override
            public String getResourceFieldName() {
                return RESOURCE_FIELD_NAME;
            }

            @Override
            public Resource<Hotel> getResource() {
                return new Resource<>() {
                    @Override
                    public String getName() {
                        return request.getHotel().getName();
                    }

                    @Override
                    public Hotel get() {
                        return request.getHotel();
                    }
                };
            }
        }, responseObserver);
    }

    public void deleteHotel(DeleteHotelRequest request,
                            StreamObserver<com.google.protobuf.Empty> responseObserver) {
        deleteResourceService.delete(request::getName, responseObserver);
    }

    // TODO: move to search service
    public void searchHotels(SearchHotelsRequest request,
                             StreamObserver<SearchHotelsResponse> responseObserver) {
    }

    private class HotelProtoMapper implements ProtoMapper<com.github.wkh131.hotelbooking.listing.model.hotel.Hotel, Hotel> {

        @Override
        public com.github.wkh131.hotelbooking.listing.model.hotel.Hotel fromProto(Hotel proto,
                                                                                  Optional<ImmutableLinkedListNode<String>> fieldPathOpt) throws StatusException {
            fieldPathOpt = fieldPathOpt.map(f -> f.addFirst(RESOURCE_FIELD_NAME))
                                       .or(() -> Optional.of(
                                               ImmutableLinkedListNode.of(RESOURCE_FIELD_NAME)));
            String resourceName = proto.getName();
            String partnerResourceName = proto.getName();
            String title = proto.getTitle();
            AddressLocation address = addressProtoMapper.fromProto(proto.getPostalAddress(), fieldPathOpt);
            GeoLocation geoLocation = coordsProtoMapper.fromProto(proto.getLocation(), fieldPathOpt);
            // TODO: add email?
            Contact contact = new Contact(
                    phoneNumberProtoMapper.fromProto(proto.getPhoneNumber(), fieldPathOpt), "");
            Rating rating = ratingsProtoMapper.fromProto(proto.getRating(), fieldPathOpt);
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
    }
}
