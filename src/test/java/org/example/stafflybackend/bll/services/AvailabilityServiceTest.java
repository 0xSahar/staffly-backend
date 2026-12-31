package org.example.stafflybackend.bll.services;

import org.example.stafflybackend.bll.domain.Availability;
import org.example.stafflybackend.dal.repositories.InMemoryAvailabilityRepository;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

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

    @Test
    void getAllAvailabilityReturnsEverySubmittedAvailability() {
        AvailabilityService service = new AvailabilityService(new InMemoryAvailabilityRepository());

        service.submitAvailability(
                new Availability("Sara", DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0))
        );
        service.submitAvailability(
                new Availability("Sara", DayOfWeek.WEDNESDAY, LocalTime.of(12, 0), LocalTime.of(18, 0))
        );

        List<Availability> all = service.getAllAvailability();

        assertEquals(2, all.size());

        assertEquals(1L, all.get(0).getId());
        assertEquals("Sara", all.get(0).getWorkerName());
        assertEquals(DayOfWeek.MONDAY, all.get(0).getDay());
        assertEquals(LocalTime.of(9, 0), all.get(0).getStartTime());
        assertEquals(LocalTime.of(17, 0), all.get(0).getEndTime());

        assertEquals(2L, all.get(1).getId());
        assertEquals("Sara", all.get(1).getWorkerName());
        assertEquals(DayOfWeek.WEDNESDAY, all.get(1).getDay());
        assertEquals(LocalTime.of(12, 0), all.get(1).getStartTime());
        assertEquals(LocalTime.of(18, 0), all.get(1).getEndTime());
    }
}
