package org.example.stafflybackend.api.mappers;

import org.example.stafflybackend.api.dto.AvailabilityRequest;
import org.example.stafflybackend.api.dto.AvailabilityResponse;
import org.example.stafflybackend.bll.domain.Availability;
import org.springframework.stereotype.Component;

@Component
public class AvailabilityMapper {

    public Availability toDomain(AvailabilityRequest request) {
        return new Availability(
                null,
                request.getWorkerName(),
                request.getDay(),
                request.getStartTime(),
                request.getEndTime()
        );
    }

    public AvailabilityResponse toResponse(Availability availability) {
        return new AvailabilityResponse(
                availability.getId(),
                availability.getWorkerName(),
                availability.getDay(),
                availability.getStartTime(),
                availability.getEndTime()
        );
    }
}