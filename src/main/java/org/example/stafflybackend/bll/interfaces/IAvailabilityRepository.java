package org.example.stafflybackend.bll.interfaces;

import org.example.stafflybackend.bll.domain.Availability;

import java.util.List;

public interface IAvailabilityRepository {
    Availability save(Availability availability);
    List<Availability> findAll();
}
