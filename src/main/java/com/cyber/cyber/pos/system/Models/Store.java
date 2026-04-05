package com.cyber.cyber.pos.system.Models;

import com.cyber.cyber.pos.system.Models.entity.BaseEntity;
import com.cyber.cyber.pos.system.Models.entity.StoreContact;
import com.cyber.cyber.pos.system.domian.StoreStatus;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Store extends BaseEntity {

    @Column(nullable = false)
    private String brand;

    @OneToOne
    private User storeAdmin;

    private String description;

    private String storeType;

    private StoreStatus status = StoreStatus.PENDING;

    @Embedded
    private StoreContact contact = new StoreContact();

}
