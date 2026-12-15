package org.example.stafflybackend.dal.repositories;

import org.example.stafflybackend.bll.domain.Availability;
import org.example.stafflybackend.bll.interfaces.IAvailabilityRepository;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;


@Repository
public class InMemoryAvailabilityRepository implements IAvailabilityRepository {

    private final List<Availability> availabilities = new ArrayList<>();
    private long nextId = 1;

    @Override
    public Availability save(Availability availability) {
        Availability saved = new Availability(
                nextId,
                availability.getWorkerName(),
                availability.getDay(),
                availability.getStartTime(),
                availability.getEndTime()
        );
        nextId++;
        availabilities.add(saved);
        return saved;
    }

    @Override
    public List<Availability> findAll() {
        return new ArrayList<>(availabilities);
    }
}
