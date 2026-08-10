package com.cms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CitizenReqDto (
        @NotBlank(message = "Aadhar Number is mandatory")
        String aadharNum,

        @NotNull(message = "DOB is mandatory")
        LocalDate dob,

        long userId
){
}
