package com.cyber.cyber.pos.system.service.Implementation;

import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.Repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserService implements UserDetailsService {
    private final IUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(username);

        if  (user == null)
            throw new UsernameNotFoundException("User not found with username: " + username);

        String role = user.getRole().toString();
        GrantedAuthority authority = new SimpleGrantedAuthority(role);

        Collection<GrantedAuthority> authorities =
                Collections.singleton(authority);

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(), user.getPassword(), authorities
        );
    }
}
