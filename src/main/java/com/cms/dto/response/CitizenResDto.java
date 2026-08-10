package com.cms.dto.response;
import java.time.LocalDate;

public record CitizenResDto(

        int citizenId,
        String username,
        String role

) {
}
