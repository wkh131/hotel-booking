package com.github.wkh131.hotelbooking.listing.v1.service;

import com.github.wkh131.hotelbooking.listing.model.ImmutableLinkedListNode;
import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.CreateRoomTypeRequest;
import com.github.wkh131.hotelbooking.listing.v1.DeleteRoomTypeRequest;
import com.github.wkh131.hotelbooking.listing.v1.GetRoomTypeRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListRoomTypesRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListRoomTypesResponse;
import com.github.wkh131.hotelbooking.listing.v1.RoomType;
import com.github.wkh131.hotelbooking.listing.v1.UpdateRoomTypeRequest;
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
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

// TODO: Implement
@Component
public class RoomTypeServiceGrpc {

    private static final String RESOURCE_FIELD_NAME = "partner";

    private static final String COLLECTION_NAME = "partners";

    private final GetResourceService<RoomType> getResourceService;

    private final CreateResourceService<RoomType> createResourceService;

    private final UpdateResourceService<RoomType> updateResourceService;

    private final DeleteResourceService deleteResourceService;

    @Autowired
    public RoomTypeServiceGrpc(final AuthorizationService authorizationService,
                               final ModelDao<com.github.wkh131.hotelbooking.listing.model.room.type.RoomType> roomTypeDao) {
        RoomTypeProtoMapper roomTypeProtoMapper = new RoomTypeProtoMapper();
        ResourceNameExpertDep resourceNameExpertDep = new DefaultResourceNameExpert(COLLECTION_NAME);
        this.getResourceService = new DefaultGetResourceService<>(authorizationService, roomTypeDao,
                resourceNameExpertDep, roomTypeProtoMapper);
        this.createResourceService = new DefaultCreateResourceService<>(authorizationService, roomTypeDao,
                resourceNameExpertDep, roomTypeProtoMapper);
        this.updateResourceService = new DefaultUpdateResourceService<>(authorizationService, roomTypeDao,
                resourceNameExpertDep, roomTypeProtoMapper);
        this.deleteResourceService = new DefaultDeleteResourceService<>(authorizationService, roomTypeDao,
                resourceNameExpertDep);
    }

    public void getRoomType(GetRoomTypeRequest request, StreamObserver<RoomType> responseObserver) {
        getResourceService.get(request::getName, responseObserver);
    }

    public void listRoomTypes(ListRoomTypesRequest request,
                              StreamObserver<ListRoomTypesResponse> responseObserver) {
    }

    public void createRoomType(CreateRoomTypeRequest request, StreamObserver<RoomType> responseObserver) {
        createResourceService.create(new CreateRequest<>() {
            @Override
            public Optional<String> getParentNameOpt() {
                return Optional.of(request.getParent());
            }

            @Override
            public String getId() {
                return request.getRoomTypeId();
            }

            @Override
            public String getResourceFieldName() {
                return RESOURCE_FIELD_NAME;
            }

            @Override
            public Resource<RoomType> getResource() {
                return new Resource<>() {
                    @Override
                    public String getName() {
                        return request.getRoomType().getName();
                    }

                    @Override
                    public RoomType get() {
                        return request.getRoomType();
                    }
                };
            }
        }, responseObserver);
    }

    public void updateRoomType(UpdateRoomTypeRequest request, StreamObserver<RoomType> responseObserver) {
        updateResourceService.update(new UpdateRequest<>() {
            @Override
            public String getResourceFieldName() {
                return RESOURCE_FIELD_NAME;
            }

            @Override
            public Resource<RoomType> getResource() {
                return new Resource<>() {
                    @Override
                    public String getName() {
                        return request.getRoomType().getName();
                    }

                    @Override
                    public RoomType get() {
                        return request.getRoomType();
                    }
                };
            }
        }, responseObserver);
    }

    public void deleteRoomType(DeleteRoomTypeRequest request,
                               StreamObserver<com.google.protobuf.Empty> responseObserver) {
        deleteResourceService.delete(request::getName, responseObserver);
    }

    private static class RoomTypeProtoMapper implements ProtoMapper<com.github.wkh131.hotelbooking.listing.model.room.type.RoomType, RoomType> {

        @Override
        public com.github.wkh131.hotelbooking.listing.model.room.type.RoomType fromProto(RoomType proto,
                                                                                         Optional<ImmutableLinkedListNode<String>> fieldPathOpt) {
            return null;
        }

        @Override
        public RoomType toProto(com.github.wkh131.hotelbooking.listing.model.room.type.RoomType rModel) {
            return null;
        }
    }
}
