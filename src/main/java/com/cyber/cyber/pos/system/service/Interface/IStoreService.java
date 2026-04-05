package com.cyber.cyber.pos.system.service.Interface;

import com.cyber.cyber.pos.system.Models.Store;
import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.domian.StoreStatus;
import com.cyber.cyber.pos.system.exception.StoreException;
import com.cyber.cyber.pos.system.exception.UserException;
import com.cyber.cyber.pos.system.payload.dto.StoreDto;

import java.util.List;
import java.util.UUID;

public interface IStoreService {
    StoreDto createStore(StoreDto storeDto, User user);
    StoreDto getStoreById(UUID id) throws StoreException;
    List<StoreDto> getAllStores();
    Store getStoreByAdmin() throws UserException;
    StoreDto updateStore(UUID id, StoreDto storeDto) throws UserException;
    void deleteStore(UUID id) throws UserException;
    StoreDto getStoreByEmployee() throws UserException;
    StoreDto moderateStore(UUID id, StoreStatus status) throws StoreException;
}
