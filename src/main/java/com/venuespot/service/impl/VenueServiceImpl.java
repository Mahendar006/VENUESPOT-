package com.venuespot.service.impl;

import com.venuespot.exception.ResourceNotFoundException;
import com.venuespot.model.Venue;
import com.venuespot.repository.VenueRepository;
import com.venuespot.service.VenueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VenueServiceImpl implements VenueService {

    @Autowired
    private VenueRepository venueRepository;

    @Override
    public List<Venue> getAllVenues() {
        return venueRepository.findAll();
    }

    @Override
    public Venue getVenueById(Long id) {
        return venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with id: " + id));
    }

    @Override
    public Venue saveVenue(Venue venue) {
        return venueRepository.save(venue);
    }

    @Override
    public Venue createVenue(Venue venue) {
        return venueRepository.save(venue);
    }

    @Override
    public Venue updateVenue(Long id, Venue venueDetails) {
        Venue existing = getVenueById(id);
        existing.setName(venueDetails.getName());
        existing.setLocation(venueDetails.getLocation());
        existing.setPrice(venueDetails.getPrice());
        existing.setCapacity(venueDetails.getCapacity());
        existing.setDescription(venueDetails.getDescription());
        return venueRepository.save(existing);
    }

    @Override
    public void deleteVenue(Long id) {
        Venue existing = getVenueById(id);
        venueRepository.delete(existing);
    }
}