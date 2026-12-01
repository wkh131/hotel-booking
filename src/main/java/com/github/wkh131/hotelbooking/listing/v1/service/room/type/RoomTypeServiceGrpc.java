package com.github.wkh131.hotelbooking.listing.v1.service.room.type;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.CreateRoomTypeRequest;
import com.github.wkh131.hotelbooking.listing.v1.DeleteRoomTypeRequest;
import com.github.wkh131.hotelbooking.listing.v1.GetRoomTypeRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListRoomTypesRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListRoomTypesResponse;
import com.github.wkh131.hotelbooking.listing.v1.RoomType;
import com.github.wkh131.hotelbooking.listing.v1.UpdateRoomTypeRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ResourceMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.create.CreateResourceServiceFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DefaultDeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.delete.DeleteResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.DefaultGetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.get.GetResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateResourceService;
import com.github.wkh131.hotelbooking.listing.v1.common.method.update.UpdateResourceServiceFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.name.ResourceNameValidatorFactory;
import com.github.wkh131.hotelbooking.listing.v1.common.request.Resource;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

import static com.github.wkh131.hotelbooking.listing.v1.service.room.type.RoomTypeProtoExpert.COLLECTION_NAME;
import static com.github.wkh131.hotelbooking.listing.v1.service.room.type.RoomTypeProtoExpert.RESOURCE_TYPE_NAME;

// TODO: Implement
@Component
public class RoomTypeServiceGrpc {

    private final GetResourceService<RoomType> getResourceService;

    private final CreateResourceService<RoomType> createResourceService;

    private final UpdateResourceService<RoomType> updateResourceService;

    private final DeleteResourceService deleteResourceService;

    @Autowired
    public RoomTypeServiceGrpc(final AuthorizationService authorizationService,
                               final CreateResourceServiceFactory<com.github.wkh131.hotelbooking.listing.model.room.type.RoomType, RoomType> createResourceServiceFactory,
                               final UpdateResourceServiceFactory<com.github.wkh131.hotelbooking.listing.model.room.type.RoomType, RoomType> updateResourceServiceFactory,
                               final ModelDao<com.github.wkh131.hotelbooking.listing.model.room.type.RoomType> modelDao,
                               final ProtoValidatorFactory<RoomType> protoValidatorFactory,
                               final ResourceNameValidatorFactory resourceNameValidatorFactory,
                               final ResourceMapper<com.github.wkh131.hotelbooking.listing.model.room.type.RoomType, RoomType> resourceMapper) {
        this.getResourceService = new DefaultGetResourceService<>(authorizationService, modelDao,
                resourceNameValidatorFactory, resourceMapper);
        this.createResourceService = createResourceServiceFactory.getCreateResourceService(COLLECTION_NAME,
                modelDao, protoValidatorFactory, resourceMapper);
        this.updateResourceService = updateResourceServiceFactory.getUpdateResourceService(modelDao,
                resourceMapper);
        this.deleteResourceService = new DefaultDeleteResourceService<>(authorizationService, modelDao,
                resourceNameValidatorFactory);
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
                return RESOURCE_TYPE_NAME;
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
                return RESOURCE_TYPE_NAME;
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
}
