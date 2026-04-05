package com.cyber.cyber.pos.system.Models;

import com.cyber.cyber.pos.system.Models.entity.BaseEntity;
import com.cyber.cyber.pos.system.domian.UserRole;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class User extends BaseEntity {

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false,  unique = true)
    @Email(message = "Email should be valid")
    private String email;

    private String phone;

    @Column(nullable = false)
    private UserRole role;

    @Column(nullable = false)
    private String password;

    @ManyToOne
    private Store store;

    private LocalDateTime LastLogin;
}
