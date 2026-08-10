package com.cms.dto.response;
import java.time.LocalDate;

public record StationHeadResDto(
        int stationHeadId,
        String stPhone,
        LocalDate joinDate,
        String username,
        String role,
        String stationTitle
) {
}
