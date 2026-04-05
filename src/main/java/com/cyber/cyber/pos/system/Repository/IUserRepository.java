package com.cyber.cyber.pos.system.Repository;

import com.cyber.cyber.pos.system.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IUserRepository extends JpaRepository<User, UUID> {
    User findByEmail(String email);
}
