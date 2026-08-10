package com.cms.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record OfficerAssignmentReqDto(

        @Size(min =50,max = 200)
        String remarks,
        @NotNull(message = "Incident ID is mandatory")
        int incidentId,
        @NotNull(message = "Officer ID is mandatory")
        int officerId,
        @NotNull(message = "StationHead ID is mandatory")
        int stationHeadId
) {
}
