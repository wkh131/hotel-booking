package com.github.wkh131.hotelbooking.listing.v1.service.room.override;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.model.room.override.RoomTypeOverrideDto;
import com.github.wkh131.hotelbooking.listing.v1.CreateRoomTypeOverrideRequest;
import com.github.wkh131.hotelbooking.listing.v1.DeleteRoomTypeOverrideRequest;
import com.github.wkh131.hotelbooking.listing.v1.GetRoomTypeOverrideRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListRoomTypeOverridesRequest;
import com.github.wkh131.hotelbooking.listing.v1.ListRoomTypeOverridesResponse;
import com.github.wkh131.hotelbooking.listing.v1.RoomTypeOverride;
import com.github.wkh131.hotelbooking.listing.v1.UpdateRoomTypeOverrideRequest;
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

import static com.github.wkh131.hotelbooking.listing.v1.service.room.override.RoomTypeOverrideProtoExpert.COLLECTION_NAME;
import static com.github.wkh131.hotelbooking.listing.v1.service.room.override.RoomTypeOverrideProtoExpert.RESOURCE_TYPE_NAME;

@Component
public class RoomTypeOverrideServiceGrpc {

    private final GetResourceService<RoomTypeOverride> getResourceService;

    private final CreateResourceService<RoomTypeOverride> createResourceService;

    private final UpdateResourceService<RoomTypeOverride> updateResourceService;

    private final DeleteResourceService deleteResourceService;

    @Autowired
    public RoomTypeOverrideServiceGrpc(final AuthorizationService authorizationService,
                                       final CreateResourceServiceFactory<RoomTypeOverrideDto,
                                               RoomTypeOverride> createResourceServiceFactory,
                                       final UpdateResourceServiceFactory<RoomTypeOverrideDto,
                                               RoomTypeOverride> updateResourceServiceFactory,
                                       final ModelDao<RoomTypeOverrideDto> modelDao,
                                       final ProtoValidatorFactory<RoomTypeOverride> protoValidatorFactory,
                                       final ResourceNameValidatorFactory resourceNameValidatorFactory,
                                       final ResourceMapper<RoomTypeOverrideDto, RoomTypeOverride> resourceMapper) {
        this.getResourceService = new DefaultGetResourceService<>(authorizationService, modelDao,
                resourceNameValidatorFactory, resourceMapper);
        this.createResourceService = createResourceServiceFactory.getCreateResourceService(COLLECTION_NAME,
                modelDao, protoValidatorFactory, resourceMapper);
        this.updateResourceService = updateResourceServiceFactory.getUpdateResourceService(modelDao,
                resourceMapper);
        this.deleteResourceService = new DefaultDeleteResourceService<>(authorizationService, modelDao,
                resourceNameValidatorFactory);
    }

    public void getRoomTypeOverride(GetRoomTypeOverrideRequest request,
                                    StreamObserver<RoomTypeOverride> responseObserver) {
        getResourceService.get(request::getName, responseObserver);
    }

    public void listRoomTypeOverrides(ListRoomTypeOverridesRequest request,
                                      StreamObserver<ListRoomTypeOverridesResponse> responseObserver) {
    }

    public void createRoomTypeOverride(CreateRoomTypeOverrideRequest request,
                                       StreamObserver<RoomTypeOverride> responseObserver) {
        createResourceService.create(new CreateRequest<>() {
            @Override
            public Optional<String> getParentNameOpt() {
                return Optional.of(request.getParent());
            }

            @Override
            public String getId() {
                return request.getRoomTypeOverrideId();
            }

            @Override
            public String getResourceFieldName() {
                return RESOURCE_TYPE_NAME;
            }

            @Override
            public Resource<RoomTypeOverride> getResource() {
                return new Resource<>() {
                    @Override
                    public String getName() {
                        return request.getRoomTypeOverride().getName();
                    }

                    @Override
                    public RoomTypeOverride get() {
                        return request.getRoomTypeOverride();
                    }
                };
            }
        }, responseObserver);
    }

    public void updateRoomTypeOverride(UpdateRoomTypeOverrideRequest request,
                                       StreamObserver<RoomTypeOverride> responseObserver) {
        updateResourceService.update(new UpdateRequest<>() {
            @Override
            public String getResourceFieldName() {
                return RESOURCE_TYPE_NAME;
            }

            @Override
            public Resource<RoomTypeOverride> getResource() {
                return new Resource<>() {
                    @Override
                    public String getName() {
                        return request.getRoomTypeOverride().getName();
                    }

                    @Override
                    public RoomTypeOverride get() {
                        return request.getRoomTypeOverride();
                    }
                };
            }
        }, responseObserver);
    }

    public void deleteRoomTypeOverride(DeleteRoomTypeOverrideRequest request,
                                       StreamObserver<com.google.protobuf.Empty> responseObserver) {
        deleteResourceService.delete(request::getName, responseObserver);
    }
}
