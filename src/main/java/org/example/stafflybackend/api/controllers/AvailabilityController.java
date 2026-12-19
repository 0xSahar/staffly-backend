package org.example.stafflybackend.api.controllers;

import org.example.stafflybackend.api.mappers.AvailabilityMapper;
import org.example.stafflybackend.bll.interfaces.IAvailabilityService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


//It tells Spring 2 things:
//
//Create one AvailabilityController when the app starts. That's the same as @Service / @Component.
//The methods in this class answer HTTP requests. Whatever a method returns is turned into JSON and sent back to the client.
@RestController
@RequestMapping("/api/availability")
public class AvailabilityController {

    private final IAvailabilityService availabilityService;
    private final AvailabilityMapper mapper;

    public AvailabilityController(IAvailabilityService availabilityService, AvailabilityMapper mapper) {
        this.availabilityService = availabilityService;
        this.mapper = mapper;
    }
}
