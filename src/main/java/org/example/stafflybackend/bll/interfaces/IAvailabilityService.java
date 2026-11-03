package org.example.stafflybackend.bll.interfaces;

import org.example.stafflybackend.bll.domain.Availability;

import java.util.List;

public interface IAvailabilityService {
    Availability submitAvailability(Availability availability);

    List<Availability> getAllAvailability();
}
