package com.venuespot.config;

import com.venuespot.model.Venue;
import com.venuespot.repository.VenueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private VenueRepository venueRepository;

    @Override
    public void run(String... args) throws Exception {
        if (venueRepository.count() == 0) {
            venueRepository.save(new Venue(null, "Grand Palace", "New York", 1500.00, 200, "Luxury event space"));
            venueRepository.save(new Venue(null, "Sunset Hall", "Los Angeles", 800.00, 100, "Cozy banquet room"));
        }
    }
}