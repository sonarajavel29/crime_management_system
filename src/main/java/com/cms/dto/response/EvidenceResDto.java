package com.cms.dto.response;

import java.time.LocalDateTime;

public record EvidenceResDto(
        int evidenceId,
        String fileName,
        String fileType,
        LocalDateTime uploadedDate,
        String incidentTitle,
        String officerUsername,
        String approvalStatus,
        String reviewRemarks,
        String filePath
) { }
