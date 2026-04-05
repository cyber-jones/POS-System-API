package com.cyber.cyber.pos.system.payload.response;

import com.cyber.cyber.pos.system.payload.dto.UserDto;
import lombok.Data;

@Data
public class AuthResponse {
    private String jwtToken;
    private String message;
    private UserDto user;
}
