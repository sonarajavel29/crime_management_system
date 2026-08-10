package com.cms.dto.request;

public record SuspectReqDto(
        String name,
        String alias,
        String identifyingMarks,
        String pastCrimes,
        String lastKnownLocation,
        String status
) {
}