package org.homework.springhomework003.Service.Impl;

import lombok.RequiredArgsConstructor;
import org.homework.springhomework003.Model.entity.Attendee;
import org.homework.springhomework003.Model.request.AttendeeRequest;
import org.homework.springhomework003.Repository.AttendeeRepository;
import org.homework.springhomework003.Service.AttendeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttentdeeServiceImpl implements AttendeeService {
    private final AttendeeRepository attendeeRepository;
    @Override
    public List<Attendee> getAllAttendees(Integer page, Integer size) {
        Integer offset = size * (page - 1);
        return attendeeRepository.getAllAttendees(offset, size);
    }

    @Override
    public Attendee getAttendeeById(Long attendeeId) {
        return attendeeRepository.getAttendeeById(attendeeId);
    }

    @Override
    public Attendee addNewAttendee(AttendeeRequest request) {
        return attendeeRepository.addNewAttendee(request);
    }

    @Override
    public Attendee updateAttendeeById(Long attendeeId, AttendeeRequest request) {
        return attendeeRepository.updateAttendeeById(attendeeId,request);
    }

    @Override
    public Attendee deleteAttendeeById(Long attendeeId) {
        return attendeeRepository.deleteAttendeeById(attendeeId);
    }
}
