package org.homework.springhomework003.Service.Impl;

import lombok.RequiredArgsConstructor;
import org.homework.springhomework003.Model.entity.Event;
import org.homework.springhomework003.Model.entity.Venue;
import org.homework.springhomework003.Repository.EventRepository;
import org.homework.springhomework003.Service.EventService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository eventRepository;


    @Override
    public List<Event> getAllEvent(Integer page, Integer size) {
        Integer offset = size * (page - 1);
        return eventRepository.getAllEvent(offset,size);
    }

    @Override
    public Event getEventById(Long eventId) {
        return eventRepository.getEventById(eventId);
    }

}
