package org.example.stafflybackend.bll.services;

import org.example.stafflybackend.bll.domain.Availability;
import org.example.stafflybackend.bll.interfaces.IAvailabilityRepository;
import org.example.stafflybackend.bll.interfaces.IAvailabilityService;

import java.util.List;
import org.springframework.stereotype.Service;


@Service
public class AvailabilityService implements IAvailabilityService {
    private final IAvailabilityRepository availabilityRepository;

    public AvailabilityService(IAvailabilityRepository availabilityRepository) {
        this.availabilityRepository = availabilityRepository;
    }

    @Override
    public Availability submitAvailability(Availability availability) {
        return availabilityRepository.save(availability);
    }

    @Override
    public List<Availability> getAllAvailability() {
        return availabilityRepository.findAll();
    }
}
