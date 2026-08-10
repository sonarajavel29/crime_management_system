package com.cms.dto.request;
import jakarta.validation.constraints.NotBlank;

public record StationReqDto (

        @NotBlank(message = "Station title is mandatory")
        String stationTitle,

        @NotBlank(message = "Station address is mandatory")
        String stationAddress


){
}
