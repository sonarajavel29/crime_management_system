package com.cms.dto.response;

public record TokenDto(

        String token,
        String expiration,
        String role

) { }
