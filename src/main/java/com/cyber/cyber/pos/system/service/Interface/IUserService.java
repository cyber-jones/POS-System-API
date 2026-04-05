package com.cyber.cyber.pos.system.service.Interface;

import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.exception.UserException;

import java.util.List;
import java.util.UUID;

public interface IUserService {
    User getUserFromJwtToken(String jwtToken) throws UserException;
    User getCurrentUser() throws UserException;
    User getUserFromEmail(String email) throws UserException;
    User getUserById(UUID id) throws UserException;
    List<User> getAllUsers();
}
