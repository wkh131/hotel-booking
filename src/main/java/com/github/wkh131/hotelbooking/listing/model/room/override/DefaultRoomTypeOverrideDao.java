package com.github.wkh131.hotelbooking.listing.model.room.override;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Default implementation of {@link ModelDao<RoomTypeOverrideDto>}.
 */
@Repository
public class DefaultRoomTypeOverrideDao implements ModelDao<RoomTypeOverrideDto> {

    @Override
    public Optional<RoomTypeOverrideDto> get(String id) {
        return Optional.empty();
    }

    @Override
    public boolean create(RoomTypeOverrideDto rModel) {
        return false;
    }

    @Override
    public boolean update(RoomTypeOverrideDto rModel) {
        return false;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
