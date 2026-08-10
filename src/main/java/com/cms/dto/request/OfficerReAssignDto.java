package com.cms.dto.request;

import jakarta.validation.constraints.NotNull;

public record OfficerReAssignDto(

        @NotNull
        int incidentId,

        @NotNull
        int oldOfficerId,

        @NotNull
        int newOfficerId,

        String remarks
) {
}
