package com.cms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EvidenceReqDto(

        @NotBlank(message = "FileName cannot be blank")
        String fileName,
        String fileType,
        @NotNull(message = "IncidentId is mandatory")
        long incidentId,
        @NotNull(message = "OfficerID is mandatory")
        long officerId
) {
}
