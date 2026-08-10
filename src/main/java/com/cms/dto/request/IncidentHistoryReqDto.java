package com.cms.dto.request;

public record IncidentHistoryReqDto(

        String oldStatus,
        String newStatus,
        String remarks,
        int incidentId
){}
