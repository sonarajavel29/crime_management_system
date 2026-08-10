package com.cms.dto.request;

import com.cms.enums.IncidentStatus;

public record IncidentStatusReqDto(
        IncidentStatus status
) {
}
