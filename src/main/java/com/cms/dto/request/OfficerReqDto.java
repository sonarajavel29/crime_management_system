package com.cms.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record OfficerReqDto (
        @NotBlank(message = "Badge Number is mandatory")
        String badgeNo,

        @NotBlank(message = "Department is mandatory")
        String department,

        @NotBlank(message = "Officer Rank is mandatory")
        String officerRank,

        @NotNull(message = "User Id is mandatory")
        long userId,

        @NotNull(message = "Station Id is mandatory")
        long stationId
){
}
