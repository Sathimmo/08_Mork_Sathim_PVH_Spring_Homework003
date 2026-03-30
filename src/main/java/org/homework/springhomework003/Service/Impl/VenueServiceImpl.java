package org.homework.springhomework003.Service.Impl;

import lombok.RequiredArgsConstructor;
import org.homework.springhomework003.Model.entity.Venue;
import org.homework.springhomework003.Model.request.VenueRequest;
import org.homework.springhomework003.Repository.VenueRepository;
import org.homework.springhomework003.Service.VenueService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;
    @Override
    public List<Venue> getAllVenue(Integer page, Integer size) {
        Integer offset = size * (page - 1);
        return venueRepository.getAllCourses(offset,size);
    }

    @Override
    public Venue getVenueById(Long venueId) {
        return venueRepository.getVenueById(venueId);
    }

    @Override
    public Venue addNewVenue(VenueRequest request) {
        return venueRepository.addNewVenue(request);
    }

    @Override
    public Venue updateVenueById(Long venueId, VenueRequest request) {
        return venueRepository.updateVenueById(venueId, request);
    }

    @Override
    public Venue deleteVenueById(Long venueId) {
        return venueRepository.deleteVenueById(venueId);
    }

}
