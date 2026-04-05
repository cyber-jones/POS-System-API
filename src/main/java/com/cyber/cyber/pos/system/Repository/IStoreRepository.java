package com.cyber.cyber.pos.system.Repository;

import com.cyber.cyber.pos.system.Models.Store;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IStoreRepository extends JpaRepository<Store, UUID> {

    Store findByStoreAdminId(UUID id);
}
