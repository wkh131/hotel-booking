package com.github.wkh131.hotelbooking.listing.v1.service.hotel;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.authz.AuthorizationService;
import com.github.wkh131.hotelbooking.listing.v1.CreateHotelRequest;
import com.github.wkh131.hotelbooking.listing.v1.DeleteHotelRequest;
import com.github.wkh131.hotelbooking.listing.v1.GetHotelRequest;
import com.github.wkh131.hotelbooking.listing.v1.Hotel;
import com.github.wkh131.hotelbooking.listing.v1.SearchHotelsRequest;
import com.github.wkh131.hotelbooking.listing.v1.SearchHotelsResponse;
import com.github.wkh131.hotelbooking.listing.v1.UpdateHotelRequest;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.DtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoMapper;
import com.github.wkh131.hotelbooking.listing.v1.common.dtoproto.ProtoValidatorFactory;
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

import static com.github.wkh131.hotelbooking.listing.v1.service.hotel.HotelProtoExpert.COLLECTION_NAME;
import static com.github.wkh131.hotelbooking.listing.v1.service.hotel.HotelProtoExpert.RESOURCE_TYPE_NAME;

/**
 * Hotel resource related implementation of methods in ListingService.
 */
@Component
public class HotelServiceGrpc {

    private final GetResourceService<Hotel> getResourceService;

    private final CreateResourceService<Hotel> createResourceService;

    private final UpdateResourceService<Hotel> updateResourceService;

    private final DeleteResourceService deleteResourceService;

    @Autowired
    public HotelServiceGrpc(final AuthorizationService authorizationService,
                            final CreateResourceServiceFactory createResourceServiceFactory,
                            final UpdateResourceServiceFactory updateResourceServiceFactory,
                            final ModelDao<com.github.wkh131.hotelbooking.listing.model.hotel.Hotel> hotelDao,
                            final ProtoValidatorFactory<Hotel> protoValidatorFactory,
                            final ResourceNameValidatorFactory resourceNameValidatorFactory,
                            final ProtoMapper<com.github.wkh131.hotelbooking.listing.model.hotel.Hotel,
                                    Hotel> protoMapper) {
        this.getResourceService = new DefaultGetResourceService<>(authorizationService, hotelDao,
                resourceNameValidatorFactory, protoMapper);
        this.createResourceService = createResourceServiceFactory.getCreateResourceService(COLLECTION_NAME,
                hotelDao, protoValidatorFactory, protoMapper,
                new DtoMapper<com.github.wkh131.hotelbooking.listing.model.hotel.Hotel>() {
                    @Override
                    public com.github.wkh131.hotelbooking.listing.model.hotel.Hotel withName(com.github.wkh131.hotelbooking.listing.model.hotel.Hotel rModel,
                                                                                             String name) {
                        return null;
                    }
                });
        this.updateResourceService = updateResourceServiceFactory.getCreateResourceService(hotelDao,
                protoMapper);
        this.deleteResourceService = new DefaultDeleteResourceService<>(authorizationService, hotelDao,
                resourceNameValidatorFactory);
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
                return RESOURCE_TYPE_NAME;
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
                return RESOURCE_TYPE_NAME;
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
}
