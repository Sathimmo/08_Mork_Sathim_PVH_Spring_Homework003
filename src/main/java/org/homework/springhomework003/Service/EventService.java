package org.homework.springhomework003.Service;

import org.homework.springhomework003.Model.entity.Event;
import org.homework.springhomework003.Model.entity.Venue;

import java.util.List;

public interface EventService {

    List<Event> getAllEvent(Integer page, Integer size);

    Event getEventById(Long eventId);
}
