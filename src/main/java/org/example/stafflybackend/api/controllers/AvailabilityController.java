package org.example.stafflybackend.api.controllers;

import org.example.stafflybackend.api.mappers.AvailabilityMapper;
import org.example.stafflybackend.bll.interfaces.IAvailabilityService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;

import org.example.stafflybackend.api.dto.AvailabilityRequest;
import org.example.stafflybackend.api.dto.AvailabilityResponse;
import org.example.stafflybackend.bll.domain.Availability;


import java.util.ArrayList;
import java.util.List;



 // Spring creates one controller at startup.
 // Its methods answer HTTP requests, and what they return becomes JSON.
@RestController
@RequestMapping("/api/availability")
public class AvailabilityController {

    private final IAvailabilityService availabilityService;
    private final AvailabilityMapper mapper;

    public AvailabilityController(IAvailabilityService availabilityService, AvailabilityMapper mapper) {
        this.availabilityService = availabilityService;
        this.mapper = mapper;
    }
    @GetMapping
    public List<AvailabilityResponse> getAll() {
        List<AvailabilityResponse> responses = new ArrayList<>();
        for (Availability availability : availabilityService.getAllAvailability()) {
            responses.add(mapper.toResponse(availability));
        }
        return responses;
    }
     @PostMapping
     @ResponseStatus(HttpStatus.CREATED)
     public AvailabilityResponse submit(@Valid @RequestBody AvailabilityRequest request) {
         Availability availability = mapper.toDomain(request);
         Availability saved = availabilityService.submitAvailability(availability);
         return mapper.toResponse(saved);
     }
}
