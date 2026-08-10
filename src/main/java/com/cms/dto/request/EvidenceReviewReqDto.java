package com.cms.dto.request;

public record EvidenceReviewReqDto(

        String approvalStatus,

        String reviewRemarks,

        long stationHeadId

) {
}