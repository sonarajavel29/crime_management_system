package com.cms.dto.response;

import com.cms.enums.AssignmentStatus;

import java.time.LocalDateTime;

public record OfficerAssignmentResDto(

        int assignmentId,
        LocalDateTime assignedDate,
        String remarks,

        AssignmentStatus assignmentStatus,

        int incidentId,
        String incidentTitle,

        int officerId,
        String badgeNo,

        int stationHeadId,
        String stPhone
) {
}
