package org.example.stafflybackend.bll.services;

import org.example.stafflybackend.bll.domain.Availability;
import org.example.stafflybackend.dal.repositories.InMemoryAvailabilityRepository;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AvailabilityServiceTest {

    @Test
    void submitAvailabilityReturnsItWithAnId() {
        AvailabilityService service = new AvailabilityService(new InMemoryAvailabilityRepository());

        Availability saved = service.submitAvailability(
                new Availability("Sara", DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0))
        );

        assertEquals(1L, saved.getId());
        assertEquals("Sara", saved.getWorkerName());
        assertEquals(DayOfWeek.MONDAY, saved.getDay());
        assertEquals(LocalTime.of(9, 0), saved.getStartTime());
        assertEquals(LocalTime.of(17, 0), saved.getEndTime());
    }
}
