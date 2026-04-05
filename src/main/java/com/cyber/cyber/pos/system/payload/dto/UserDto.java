package com.cyber.cyber.pos.system.payload.dto;

import com.cyber.cyber.pos.system.Models.Store;
import com.cyber.cyber.pos.system.domian.UserRole;
import com.cyber.cyber.pos.system.payload.dto.entity.BaseEntity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserDto extends BaseEntity {

    private String fullName;

    private String email;

    private String phone;

    private UserRole role;

    private String password;

    private String LastLogin;

    private Store store;
}
