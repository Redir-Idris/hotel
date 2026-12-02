package com.example.hotel.security;

import jakarta.validation.constraints.NotBlank;

// Login: username & pw sent by client
public record LoginRequest(

        @NotBlank(message = "Username must not be blank")
        String username,

        @NotBlank(message = "Password must not be balank")
        String password
) {

}
