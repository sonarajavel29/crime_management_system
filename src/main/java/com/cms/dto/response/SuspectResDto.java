package com.cms.dto.response;

public record SuspectResDto(
        long suspectId,
        String name,
        String alias,
        String identifyingMarks,
        String pastCrimes,
        String lastKnownLocation,
        String status
) {
}