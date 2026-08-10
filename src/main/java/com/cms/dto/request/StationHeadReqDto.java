package com.cms.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StationHeadReqDto(
        @NotBlank(message = "Phone number is mandatory")
        String stPhone,

        @NotNull(message = "User Id is mandatory")
        Integer userId,

        @NotNull(message = "Station Id is mandatory")
        Integer stationId
) {
}
