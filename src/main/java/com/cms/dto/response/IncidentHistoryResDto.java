package com.cms.dto.response;

import java.time.LocalDateTime;

public record IncidentHistoryResDto (
        int historyId,
        String oldStatus,
        String newStatus,
        LocalDateTime updatedDate,
        String remarks,

        int incidentId,
        String incidentTitle
){
}
