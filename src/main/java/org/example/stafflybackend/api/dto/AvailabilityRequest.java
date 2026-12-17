package org.example.stafflybackend.api.dto;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class AvailabilityRequest {

    private String workerName;
    private DayOfWeek day;
    private LocalTime startTime;
    private LocalTime endTime;

    public AvailabilityRequest() {
    }

    public String getWorkerName() { return workerName; }
    public void setWorkerName(String workerName) { this.workerName = workerName; }

    public DayOfWeek getDay() { return day; }
    public void setDay(DayOfWeek day) { this.day = day; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
}
