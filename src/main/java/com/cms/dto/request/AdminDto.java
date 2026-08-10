package com.cms.dto.request;

import com.cms.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AdminDto(

        @NotBlank(message = "Name is mandatory")
        String username,

        @NotBlank(message = "Password is mandatory")
        @Size(min = 5,max = 15)
        String password

) {
}