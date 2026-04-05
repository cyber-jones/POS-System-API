package com.cyber.cyber.pos.system.service.Interface;

import com.cyber.cyber.pos.system.exception.UserException;
import com.cyber.cyber.pos.system.payload.dto.UserDto;
import com.cyber.cyber.pos.system.payload.response.AuthResponse;

public interface IAuthService {
    AuthResponse signUp(UserDto userDto) throws UserException;
    AuthResponse login(UserDto userDto) throws UserException;
}
