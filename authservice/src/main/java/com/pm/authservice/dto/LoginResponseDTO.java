package com.pm.authservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponseDTO {

    public LoginResponseDTO(String token) {
        this.token = token;
    }

    private final String token;
}
