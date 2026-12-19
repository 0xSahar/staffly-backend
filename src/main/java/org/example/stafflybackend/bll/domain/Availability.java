package org.example.stafflybackend.bll.domain;

import java.time.DayOfWeek;
import java.time.LocalTime;

public class Availability {

    //fields/data
    private Long id;
    private String workerName;
    private DayOfWeek day;
    private LocalTime startTime;
    private LocalTime endTime;


    public Availability(String workerName, DayOfWeek day, LocalTime startTime, LocalTime endTime)
    {
        this(null, workerName,day,startTime,endTime);
    }

// Constructor
    public Availability(Long id, String workerName, DayOfWeek day, LocalTime startTime, LocalTime endTime) {
        if (workerName == null || workerName.isBlank()) {
            throw new IllegalArgumentException("Worker name is required");
        }
        if (day == null || startTime == null || endTime == null) {
            throw new IllegalArgumentException("Day, start time and end time are required");
        }
        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException("End time must be after start time");
        }
        this.id = id;
        this.workerName = workerName.trim();
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }


    //getters
    public Long getId() { return id; }
    public String getWorkerName() { return workerName; }
    public DayOfWeek getDay() { return day; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
}

