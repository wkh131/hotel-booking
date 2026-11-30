package com.github.wkh131.hotelbooking.listing.model.room.type;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.Optional;

/**
 * Default implementation of {@link ModelDao<RoomType>}.
 */
@Repository
public class DefaultRoomTypeDao implements ModelDao<RoomType> {

    @Autowired
    public DefaultRoomTypeDao(final DataSource dataSource) {

    }

    @Override
    public Optional<RoomType> get(String id) {
        return Optional.empty();
    }

    @Override
    public boolean create(RoomType rModel) {
        return false;
    }

    @Override
    public boolean update(RoomType rModel) {
        return false;
    }

    @Override
    public boolean delete(String id) {
        return false;
    }
}
