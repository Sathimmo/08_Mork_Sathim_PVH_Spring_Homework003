package org.homework.springhomework003.Repository;

import org.apache.ibatis.annotations.*;
import org.homework.springhomework003.Model.entity.Attendee;
import org.homework.springhomework003.Model.entity.Event;
import org.homework.springhomework003.Model.entity.Venue;

import java.util.List;

@Mapper
public interface EventRepository {
    @Results(id = "eventMapper", value = {
            @Result(property = "eventId", column = "event_id", id = true),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venue", column = "venue_id",
                    one = @One(select = "org.homework.springhomework003.Repository.VenueRepository.getVenueById")),
            @Result(property = "attendees", column = "event_id",
                    many = @Many(select = "org.homework.springhomework003.Repository.AttendeeRepository.getAttendeesByEventId"))
    })
    @Select("SELECT * FROM events OFFSET #{offset} LIMIT #{size}")
    List<Event> getAllEvent( Integer offset, Integer size);

    @Select("""
        SELECT a.* FROM attendees a
        INNER JOIN event_attendees ea ON a.attendee_id = ea.attendee_id
        WHERE ea.event_id = #{eventId}
    """)
    @ResultMap("attendeeMapper")
    List<Attendee> getAttendeesByEventId(Long eventId);

    @ResultMap("eventMapper")
    @Select("SELECT * FROM events WHERE event_id = #{eventId}")
    Event getEventById(Long eventId);
}
