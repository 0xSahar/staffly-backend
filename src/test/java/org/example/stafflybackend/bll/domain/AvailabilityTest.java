package org.example.stafflybackend.bll.domain;

import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AvailabilityTest {

    @Test
    void createsAvailabilityWithValidData() {
        Availability availability = new Availability("Sara", DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0));

        assertNull(availability.getId());
        assertEquals("Sara", availability.getWorkerName());
        assertEquals(DayOfWeek.MONDAY, availability.getDay());
        assertEquals(LocalTime.of(9, 0), availability.getStartTime());
        assertEquals(LocalTime.of(17, 0), availability.getEndTime());
    }
}
