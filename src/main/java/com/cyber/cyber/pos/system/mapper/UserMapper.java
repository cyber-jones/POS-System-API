package com.cyber.cyber.pos.system.mapper;

import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.payload.dto.UserDto;

public class UserMapper {

    public static UserDto toDTO(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId().toString());
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setPassword(user.getPhone());
        dto.setRole(user.getRole());
        dto.setCreatedAt(user.getCreatedAt().toString());
        dto.setUpdatedAt(user.getUpdatedAt().toString());
        dto.setLastLogin(user.getLastLogin().toString());

        return dto;
    }
}
