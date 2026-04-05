package com.cyber.cyber.pos.system.mapper;

import com.cyber.cyber.pos.system.Models.Store;
import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.payload.dto.StoreDto;

import java.time.LocalDateTime;
import java.util.UUID;

public class StoreMapper {

    public static StoreDto toDTO(Store store) {
        StoreDto dto = new StoreDto();
        dto.setId(store.getId().toString());
        dto.setBrand(store.getBrand());
        dto.setDescription(store.getDescription());
        dto.setStoreAdmin(store.getStoreAdmin());
        dto.setStoreType(store.getStoreType());
        dto.setContact(store.getContact());
        dto.setCreatedAt(store.getCreatedAt().toString());
        dto.setUpdatedAt(store.getUpdatedAt().toString());
        dto.setStatus(store.getStatus());

        return dto;
    }

    public static Store toEntity(StoreDto storeDto, User storeAdmin) {
        Store store = new Store();
        store.setId(UUID.fromString(storeDto.getId()));
        store.setBrand(storeDto.getBrand());
        store.setDescription(storeDto.getDescription());
        store.setStoreAdmin(storeAdmin);
        store.setStoreType(storeDto.getStoreType());
        store.setContact(storeDto.getContact());
        store.setCreatedAt(LocalDateTime.parse(storeDto.getCreatedAt()));
        store.setUpdatedAt(LocalDateTime.parse(storeDto.getUpdatedAt()));
        store.setStatus(storeDto.getStatus());

        return store;
    }
}
