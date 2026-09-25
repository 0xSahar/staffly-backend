package org.example.stafflybackend.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StaffController {

    @GetMapping("/api/staff")
    public String getStaff() {
        return "Alex, Sahar, Jeremy";
    }
}
