package org.example.stafflybackend.bll.repositories;

import org.example.stafflybackend.bll.domain.Availability;

import java.util.List;

public interface AvailabilityRepository {
    Availability save(Availability availability);

    List<Availability> findAll();
}
