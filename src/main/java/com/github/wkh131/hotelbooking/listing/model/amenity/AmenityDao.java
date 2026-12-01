package com.github.wkh131.hotelbooking.listing.model.amenity;

import java.util.Optional;

/**
 * Data Access Object for {@link AmenityDto}.
 */
public interface AmenityDao {

    /**
     * Finds an Amenity by ID.
     *
     * @param id the id of the Amenity.
     * @return an optional containing the Amenity, if found, otherwise empty.
     */
    Optional<AmenityDto> findAmenity(String id);

    /**
     * Creates an Amenity.
     *
     * @param amenityDto the Amenity to create.
     * @return true if not already existed and is created, otherwise false.
     */
    boolean createAmenity(AmenityDto amenityDto);

    /**
     * Updates an Amenity.
     *
     * @param amenityDto the value of the Amenity to update to.
     * @return true if already existed and is updated, otherwise false.
     */
    boolean updateAmenity(AmenityDto amenityDto);

    /**
     * Deletes an Amenity.
     *
     * @param id the id of the Amenity to delete.
     * @return true if already existed and is deleted, otherwise false.
     */
    boolean deleteAmenity(String id);
}
