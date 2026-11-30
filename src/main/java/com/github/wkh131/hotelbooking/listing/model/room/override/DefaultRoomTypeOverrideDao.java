package com.github.wkh131.hotelbooking.listing.model.room.override;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Default implementation of {@link ModelDao<RoomTypeOverride>}.
 */
@Repository
public class DefaultRoomTypeOverrideDao implements ModelDao<RoomTypeOverride> {
    
    @Override
    public Optional<RoomTypeOverride> get(String id) {
        return Optional.empty();
    }

    @Override
    public boolean create(RoomTypeOverride rModel) {
        return false;
    }

    @Override
    public boolean update(RoomTypeOverride rModel) {
        return false;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
