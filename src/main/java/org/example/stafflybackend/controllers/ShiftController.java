package org.example.stafflybackend.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class ShiftController {
    @GetMapping("/api/shifts")
    public String getShifts() {
        return "Monday: Alex, Tuesday: Sahar, Wednesday: Jeremy";
    }
}
