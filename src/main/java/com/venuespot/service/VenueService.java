package com.venuespot.service;

import com.venuespot.model.Venue;
import java.util.List;

public interface VenueService {
    List<Venue> getAllVenues();
    Venue getVenueById(Long id);
    Venue saveVenue(Venue venue);
    Venue createVenue(Venue venue);
    Venue updateVenue(Long id, Venue venueDetails);
    void deleteVenue(Long id);
}