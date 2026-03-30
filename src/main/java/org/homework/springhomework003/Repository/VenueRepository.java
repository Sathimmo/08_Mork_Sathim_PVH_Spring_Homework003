package org.homework.springhomework003.Repository;

import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.*;
import org.homework.springhomework003.Model.entity.Venue;
import org.homework.springhomework003.Model.request.VenueRequest;

import java.util.List;

@Mapper

public interface VenueRepository {
    @Results(id = "venueMapper" , value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name")
    })
    @Select("""
        SELECT * FROM venues OFFSET #{offset} LIMIT #{size}
    """)
    List<Venue> getAllCourses(Integer offset, Integer size);

    @ResultMap("venueMapper")
    @Select("""
        SELECT * FROM venues WHERE venue_id = #{venueId};
    """)
    Venue getVenueById(Long venueId);

    @ResultMap("venueMapper")
    @Select("""
        INSERT INTO venues (venue_name, location)
        VALUES (#{req.venueName}, #{req.location})
        RETURNING *
    """)
    Venue addNewVenue(@Param("req") VenueRequest request);

    @ResultMap("venueMapper")
    @Select("""
        UPDATE venues
        SET venue_name = #{req.venueName}, 
            location = #{req.location}
        WHERE venue_id = #{venueId}
        RETURNING *
    """)
    Venue updateVenueById(Long venueId,@Param("req") VenueRequest request);

    @ResultMap("venueMapper")
    @Select("""
        DELETE FROM venues
        WHERE venue_id = #{venueId}
        RETURNING *
    """)
    Venue deleteVenueById(Long venueId);
}
