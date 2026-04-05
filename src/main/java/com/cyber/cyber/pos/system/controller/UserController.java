package com.cyber.cyber.pos.system.controller;

import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.configuration.JwtConstant;
import com.cyber.cyber.pos.system.exception.UserException;
import com.cyber.cyber.pos.system.mapper.UserMapper;
import com.cyber.cyber.pos.system.payload.dto.UserDto;
import com.cyber.cyber.pos.system.service.Interface.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final IUserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserDto> getUserProfile(
            @RequestHeader(JwtConstant.JWT_Header)  String jwtToken) throws UserException {
        System.out.println("jwtToken: " + jwtToken);
        User user = userService.getUserFromJwtToken(jwtToken);
        return ResponseEntity.ok(UserMapper.toDTO(user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUseById(
            @RequestHeader(JwtConstant.JWT_Header) String jwtToken,
            @PathVariable UUID id
    ) throws UserException {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(UserMapper.toDTO(user));
    }
}
