package org.homework.springhomework003.Service;

import org.homework.springhomework003.Model.entity.Venue;
import org.homework.springhomework003.Model.request.VenueRequest;

import java.util.List;

public interface VenueService {

    List<Venue> getAllVenue(Integer page, Integer size);

    Venue getVenueById(Long venueId);

    Venue addNewVenue(VenueRequest request);

    Venue updateVenueById(Long venueId, VenueRequest request);

    Venue deleteVenueById(Long venueId);
}
