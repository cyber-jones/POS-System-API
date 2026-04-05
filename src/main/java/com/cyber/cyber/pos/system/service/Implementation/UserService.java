package com.cyber.cyber.pos.system.service.Implementation;

import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.Repository.IUserRepository;
import com.cyber.cyber.pos.system.configuration.JwtProvider;
import com.cyber.cyber.pos.system.exception.UserException;
import com.cyber.cyber.pos.system.service.Interface.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final IUserRepository userRepository;
    private final JwtProvider jwtProvider;

    @Override
    public User getUserFromJwtToken(String jwtToken) throws UserException {
        String email = jwtProvider.getEmailFromToken(jwtToken);
        User user = userRepository.findByEmail(email);

        if (null == user)
            throw new UserException("Invalid token");

        return user;
    }

    @Override
    public User getCurrentUser() throws UserException {
        String email = Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();
        User user = userRepository.findByEmail(email);
        if (null == user)
            throw new UserException("User not found");

        return user;
    }

    @Override
    public User getUserFromEmail(String email) throws UserException {
        User user = userRepository.findByEmail(email);
        if (null == user)
            throw new UserException("User not found");

        return user;
    }

    @Override
    public User getUserById(UUID id) throws UserException {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserException("User not found with id: " + id));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
