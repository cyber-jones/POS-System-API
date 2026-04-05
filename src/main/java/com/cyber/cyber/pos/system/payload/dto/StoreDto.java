package com.cyber.cyber.pos.system.payload.dto;


import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.Models.entity.StoreContact;
import com.cyber.cyber.pos.system.domian.StoreStatus;
import com.cyber.cyber.pos.system.payload.dto.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.HashSet;
import java.util.Set;

@Data
@EqualsAndHashCode(callSuper = false)
public class StoreDto extends BaseEntity {

    private String brand;

//    private Set<User> storeAdmin = new HashSet<>();
    private User storeAdmin;

    private String description;

    private String storeType;

    private StoreContact contact;

    private StoreStatus status;
}
