package com.github.wkh131.hotelbooking.listing.v1.service.room.override;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.v1.CreateRoomTypeOverrideRequest;
import com.github.wkh131.hotelbooking.listing.v1.DeleteRoomTypeOverrideRequest;
import com.github.wkh131.hotelbooking.listing.v1.GetRoomTypeOverrideRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListRoomTypeOverridesRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListRoomTypeOverridesResponse;
import com.github.wkh131.hotelbooking.listing.v1.RoomTypeOverride;
import com.github.wkh131.hotelbooking.listing.v1.UpdateRoomTypeOverrideRequest;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RoomTypeOverrideServiceGrpc {

    @Autowired
    public RoomTypeOverrideServiceGrpc(final ModelDao<com.github.wkh131.hotelbooking.listing.model.room.override.RoomTypeOverride> roomTypeOverrideDao) {
    }

    public void getRoomTypeOverride(GetRoomTypeOverrideRequest request,
                                    StreamObserver<RoomTypeOverride> responseObserver) {
    }

    public void listRoomTypeOverrides(ListRoomTypeOverridesRequest request,
                                      StreamObserver<ListRoomTypeOverridesResponse> responseObserver) {
    }

    public void createRoomTypeOverride(CreateRoomTypeOverrideRequest request,
                                       StreamObserver<RoomTypeOverride> responseObserver) {
    }

    public void updateRoomTypeOverride(UpdateRoomTypeOverrideRequest request,
                                       StreamObserver<RoomTypeOverride> responseObserver) {
    }

    public void deleteRoomTypeOverride(DeleteRoomTypeOverrideRequest request,
                                       StreamObserver<com.google.protobuf.Empty> responseObserver) {
    }
}
