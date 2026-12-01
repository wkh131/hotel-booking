package com.github.wkh131.hotelbooking.listing.v1.service.amenity;

import com.github.wkh131.hotelbooking.listing.model.amenity.AmenityDao;
import com.github.wkh131.hotelbooking.listing.v1.Amenity;
import com.github.wkh131.hotelbooking.listing.v1.CreateAmenityRequest;
import com.github.wkh131.hotelbooking.listing.v1.DeleteAmenityRequest;
import com.github.wkh131.hotelbooking.listing.v1.GetAmenityRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListAmenitiesRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListAmenitiesResponse;
import com.github.wkh131.hotelbooking.listing.v1.UpdateAmenityRequest;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Component;

@Component
public class AmenityServiceGrpc {

    private final AmenityDao amenityDao;

    public AmenityServiceGrpc(final AmenityDao amenityDao) {
        this.amenityDao = amenityDao;
    }

    public void getAmenity(GetAmenityRequest request, StreamObserver<Amenity> responseObserver) {
    }

    public void listAmenities(ListAmenitiesRequest request,
                              StreamObserver<ListAmenitiesResponse> responseObserver) {
    }

    public void createAmenity(CreateAmenityRequest request, StreamObserver<Amenity> responseObserver) {
    }

    public void updateAmenity(UpdateAmenityRequest request, StreamObserver<Amenity> responseObserver) {
    }

    public void deleteAmenity(DeleteAmenityRequest request,
                              StreamObserver<com.google.protobuf.Empty> responseObserver) {
    }
}
