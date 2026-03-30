package org.homework.springhomework003.Service;

import org.homework.springhomework003.Model.entity.Attendee;
import org.homework.springhomework003.Model.request.AttendeeRequest;

import java.util.List;

public interface AttendeeService {
    List<Attendee> getAllAttendees(Integer page, Integer size);

    Attendee getAttendeeById(Long attendeeId);

    Attendee addNewAttendee(AttendeeRequest request);

    Attendee updateAttendeeById(Long attendeeId, AttendeeRequest request);

    Attendee deleteAttendeeById(Long attendeeId);
}
