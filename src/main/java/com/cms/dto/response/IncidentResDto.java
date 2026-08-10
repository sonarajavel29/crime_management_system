package com.cms.dto.response;

import com.cms.enums.IncidentStatus;

import java.time.LocalDateTime;

public record IncidentResDto(

        int incidentId,
        String FIRNo,
        String title,
        String incidentType,
        String location,
        IncidentStatus status,
        LocalDateTime reportedDate,

        String citizenUsername,
        String stationHeadUsername

) {
}
