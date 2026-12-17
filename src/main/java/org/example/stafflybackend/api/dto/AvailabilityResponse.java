package org.example.stafflybackend.api.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class AvailabilityResponse {

    private final Long id;
    private final String workerName;
    private final DayOfWeek day;
    private final LocalTime startTime;
    private final LocalTime endTime;

    public AvailabilityResponse(Long id, String workerName, DayOfWeek day, LocalTime startTime, LocalTime endTime) {
        this.id = id;
        this.workerName = workerName;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Long getId() { return id; }
    public String getWorkerName() { return workerName; }
    public DayOfWeek getDay() { return day; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
}
