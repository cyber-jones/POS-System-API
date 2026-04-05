package com.cyber.cyber.pos.system.service.Implementation;

import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.Repository.IUserRepository;
import com.cyber.cyber.pos.system.configuration.JwtProvider;
import com.cyber.cyber.pos.system.domian.UserRole;
import com.cyber.cyber.pos.system.exception.UserException;
import com.cyber.cyber.pos.system.mapper.UserMapper;
import com.cyber.cyber.pos.system.payload.dto.UserDto;
import com.cyber.cyber.pos.system.payload.response.AuthResponse;
import com.cyber.cyber.pos.system.service.Interface.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;

@Service
@RequiredArgsConstructor
public class AuthService implements IAuthService {
    private final IUserRepository  userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final CustomUserService customUserService;

    @Override
    public AuthResponse signUp(UserDto userDto) throws UserException {
        User user = userRepository.findByEmail(userDto.getEmail());

        if (user != null)
            throw new UserException("Email id already registered!");

        if (userDto.getRole().equals(UserRole.ROLE_ADMIN))
            throw new UserException("Role Admin is not allowed!");

        User newUser = new User();
        newUser.setEmail(userDto.getEmail());
        newUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
        newUser.setRole(UserRole.ROLE_USER);
        newUser.setFullName(userDto.getFullName());
        newUser.setPhone(userDto.getPhone());
        newUser.setLastLogin(LocalDateTime.now());
        newUser.setCreatedAt(LocalDateTime.now());
        newUser.setUpdatedAt(LocalDateTime.now());
        User savedUser = userRepository.save(newUser);

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(userDto.getEmail(), userDto.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtProvider.generateToken(authentication);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwtToken(jwt);
        authResponse.setMessage("Registered Successfully!");
        authResponse.setUser(UserMapper.toDTO(savedUser));

        return authResponse;
    }

    @Override
    public AuthResponse login(UserDto userDto) throws UserException {
        String email = userDto.getEmail();
        String password = userDto.getPassword();
        Authentication authentication = authenticate(email, password);

        SecurityContextHolder.getContext().setAuthentication(authentication);
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        String role = authorities.iterator().next().getAuthority();
        String jwt = jwtProvider.generateToken(authentication);

        User user = userRepository.findByEmail(email);
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwtToken(jwt);
        authResponse.setMessage("LoggedIn Successfully!");
        authResponse.setUser(UserMapper.toDTO(user));

        return authResponse;
    }

    private Authentication authenticate(String email, String password) throws UserException {
        UserDetails userDetails = customUserService.loadUserByUsername(email);

        if (!passwordEncoder.matches(password, userDetails.getPassword()))
            throw new UserException("Password doesn't match");

        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
    }
}
