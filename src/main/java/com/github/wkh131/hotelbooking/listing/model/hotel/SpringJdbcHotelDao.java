package com.github.wkh131.hotelbooking.listing.model.hotel;

import com.github.wkh131.hotelbooking.listing.model.ModelDao;
import com.github.wkh131.hotelbooking.listing.model.contact.AddressLocation;
import com.github.wkh131.hotelbooking.listing.model.contact.Contact;
import com.github.wkh131.hotelbooking.listing.model.contact.GeoLocation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.Optional;

/**
 * Spring-JDBC implementation of {@link ModelDao<HotelDto>}.
 */
@Repository
public class SpringJdbcHotelDao implements ModelDao<HotelDto> {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public SpringJdbcHotelDao(final DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @Override
    public Optional<HotelDto> get(String id) {
        final String sqlGetHotel = """
                select partners.resource_name as partners_resource_name,
                       hotels.title,
                       hotels.address_line,
                       hotels.locality,
                       hotels.state_province,
                       hotels.country_code,
                       hotels.postal_code,
                       hotels.phone_number,
                       hotels.email_address,
                       hotels.latitude,
                       hotels.longitude,
                       hotels.rating_value,
                       hotels.rating_out_of
                from hotels
                         join partners
                              using (partner_id)
                where hotels.resource_name = ?
                """;
        HotelDto hotelDto = jdbcTemplate.queryForObject(sqlGetHotel, (resultSet, rowNum) -> {
            String partnerResourceName = resultSet.getString("partner_resource_name");
            String title = resultSet.getString("title");
            String addressLine = resultSet.getString("address_line");
            String locality = resultSet.getString("locality");
            String countryCode = resultSet.getString("state_province");
            String countryCode1 = resultSet.getString("country_code");
            String postalCode = resultSet.getString("postal_code");
            String phoneNumber = resultSet.getString("phone_number");
            String emailAddress = resultSet.getString("email_address");
            float latitude = resultSet.getFloat("latitude");
            float longitude = resultSet.getFloat("longitude");
            float ratingValue = resultSet.getFloat("rating_value");
            float ratingOutOf = resultSet.getFloat("rating_out_of");
            RatingDto ratingDto = new RatingDto("", ratingValue, ratingOutOf);
            return new HotelDto(id, partnerResourceName, title,
                    new AddressLocation(addressLine, locality, countryCode, countryCode1, postalCode),
                    new GeoLocation(latitude, longitude), new Contact(phoneNumber, emailAddress), ratingDto);
        }, id);
        return Optional.ofNullable(hotelDto);
    }

    @Override
    public boolean create(HotelDto hotelDto) {
        final String sqlCreateHotel = """
                insert
                into hotels(resource_name,
                            partner_id,
                            title,
                            address_line,
                            locality,
                            state_province,
                            country_code,
                            postal_code,
                            phone_number,
                            email_address,
                            latitude,
                            longitude,
                            rating_value,
                            rating_out_of)
                with pval as (select partner_id
                              from partners
                              where resource_name = ?)
                select ?, partner_id, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?
                from pval
                """;
        try {
            this.jdbcTemplate.update(sqlCreateHotel, hotelDto.partnerResourceName(), hotelDto.resourceName(),
                    hotelDto.title(), hotelDto.address().addressLine(), hotelDto.address().locality(),
                    hotelDto.address().stateProvince(), hotelDto.address().countryCode(),
                    hotelDto.address().postalCode(), hotelDto.contact().phoneNumber(),
                    hotelDto.contact().emailAddress(), hotelDto.geoLocation().latitude(),
                    hotelDto.geoLocation().longitude(), hotelDto.ratingDto().value(),
                    hotelDto.ratingDto().outOf());
            return true;
        } catch (DuplicateKeyException e) {
            return false;
        }
    }

    @Override
    public boolean update(HotelDto hotelDto) {
        final String sqlUpdateHotel = """
                update hotels
                set title          = ?,
                    address_line   = ?,
                    locality       = ?,
                    state_province = ?,
                    country_code   = ?,
                    postal_code    = ?,
                    phone_number   = ?,
                    email_address  = ?,
                    latitude       = ?,
                    longitude      = ?,
                    rating_value   = ?,
                    rating_out_of  = ?
                where resource_name = ?
                """;
        int updateCount = this.jdbcTemplate.update(sqlUpdateHotel, hotelDto.title(),
                hotelDto.address().addressLine(), hotelDto.address().locality(),
                hotelDto.address().stateProvince(), hotelDto.address().countryCode(),
                hotelDto.address().postalCode(), hotelDto.contact().phoneNumber(),
                hotelDto.contact().emailAddress(), hotelDto.geoLocation().latitude(),
                hotelDto.geoLocation().longitude(), hotelDto.ratingDto().value(),
                hotelDto.ratingDto().outOf(), hotelDto.resourceName());
        return updateCount == 1;
    }

    @Override
    public boolean delete(String id) {
        final String sqlDeleteHotel = """
                delete
                from hotels
                where resource_name = ?
                """;
        int deleteCount = this.jdbcTemplate.update(sqlDeleteHotel, id);
        return deleteCount == 1;
    }
}
