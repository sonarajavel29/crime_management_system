package com.cms.dto.response;
import com.cms.enums.Role;

public record TokenDto(

        String token,
        String expiration,
        String role

) { }
