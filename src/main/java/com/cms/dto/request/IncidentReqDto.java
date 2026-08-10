package com.cms.dto.request;

import jakarta.validation.constraints.NotBlank;

public record IncidentReqDto(

        String FIRNo,
        @NotBlank(message = "Title is mandatory")
        String title,
        @NotBlank(message = "Description is mandatory")
        String description,
        String incidentType,
        @NotBlank(message = "Location is mandatory")
        String location,

        long citizenId,
        long stationId

) {
}
