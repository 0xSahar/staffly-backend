package org.example.stafflybackend.bll.domain;

import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @Test
    void rejectsBlankWorkerName() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Availability("   ", DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0))
        );

        assertEquals("Worker name is required", exception.getMessage());
    }

    @Test
    void rejectsMissingWorkerName() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Availability(null, DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(17, 0))
        );

        assertEquals("Worker name is required", exception.getMessage());
    }

    @Test
    void rejectsMissingDay() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Availability("Sara", null, LocalTime.of(9, 0), LocalTime.of(17, 0))
        );

        assertEquals("Day, start time and end time are required", exception.getMessage());
    }

    @Test
    void rejectsMissingStartTime() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Availability("Sara", DayOfWeek.MONDAY, null, LocalTime.of(17, 0))
        );

        assertEquals("Day, start time and end time are required", exception.getMessage());
    }

    @Test
    void rejectsMissingEndTime() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Availability("Sara", DayOfWeek.MONDAY, LocalTime.of(9, 0), null)
        );

        assertEquals("Day, start time and end time are required", exception.getMessage());
    }

    @Test
    void rejectsEndTimeBeforeStartTime() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Availability("Sara", DayOfWeek.MONDAY, LocalTime.of(17, 0), LocalTime.of(9, 0))
        );

        assertEquals("End time must be after start time", exception.getMessage());
    }

    @Test
    void rejectsEndTimeEqualToStartTime() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Availability("Sara", DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(9, 0))
        );

        assertEquals("End time must be after start time", exception.getMessage());
    }
}
