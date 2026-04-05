package com.cyber.cyber.pos.system.controller;

import com.cyber.cyber.pos.system.exception.UserException;
import com.cyber.cyber.pos.system.payload.dto.UserDto;
import com.cyber.cyber.pos.system.payload.response.AuthResponse;
import com.cyber.cyber.pos.system.service.Interface.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(
            @RequestBody UserDto userDto) throws UserException {
        return  ResponseEntity.ok(authService.signUp(userDto));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody UserDto userDto) throws UserException {
        return  ResponseEntity.ok(authService.login(userDto));
    }
}
