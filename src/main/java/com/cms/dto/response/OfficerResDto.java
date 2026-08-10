package com.cms.dto.response;

import java.time.LocalDate;

public record OfficerResDto(

        int officerId,
        String badgeNo,
        String department,
        String officerRank,
        LocalDate joinDate,
        String username,
        String role,
        String stationTitle,
        String stationAddress
) {
}
