package com.cyber.cyber.pos.system.service.Implementation;

import com.cyber.cyber.pos.system.Models.Store;
import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.Models.entity.StoreContact;
import com.cyber.cyber.pos.system.Repository.IStoreRepository;
import com.cyber.cyber.pos.system.Repository.IUserRepository;
import com.cyber.cyber.pos.system.domian.StoreStatus;
import com.cyber.cyber.pos.system.exception.StoreException;
import com.cyber.cyber.pos.system.exception.UserException;
import com.cyber.cyber.pos.system.mapper.StoreMapper;
import com.cyber.cyber.pos.system.payload.dto.StoreDto;
import com.cyber.cyber.pos.system.service.Interface.IStoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StoreService implements IStoreService {
    private final IUserRepository userRepository;
    private final IStoreRepository storeRepository;
    private final UserService userService;

    @Override
    public StoreDto createStore(StoreDto storeDto, User user) {
        Store store = StoreMapper.toEntity(storeDto, user);

        return StoreMapper.toDTO(storeRepository.save(store));
    }

    @Override
    public StoreDto getStoreById(UUID id) throws StoreException {
        var store = storeRepository.findById(id)
                .orElseThrow(() -> new StoreException("Store not found!"));

        return StoreMapper.toDTO(store);
    }

    @Override
    public List<StoreDto> getAllStores() {
        var stores = storeRepository.findAll();

        return stores.stream().map(StoreMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public Store getStoreByAdmin() throws UserException {
        User admin = userService.getCurrentUser();
        return storeRepository.findByStoreAdminId(admin.getId());
    }

    @Override
    public StoreDto updateStore(UUID id, StoreDto storeDto) throws UserException {
        User currentUser = Optional.ofNullable(userService.getCurrentUser())
                .orElseThrow(() -> new UserException("You dont have permission to access this store!"));

        Store store = Optional.ofNullable(storeRepository.findByStoreAdminId(currentUser.getId()))
                .orElseThrow(() -> new UserException("Store not found!"));

        store.setBrand(storeDto.getBrand());
        store.setDescription(storeDto.getDescription());

        if (storeDto.getStoreType() != null)
            store.setStoreType(storeDto.getStoreType());

        if (storeDto.getContact() != null) {
            StoreContact contact = StoreContact.builder()
                    .address(storeDto.getContact().getAddress())
                    .phone(storeDto.getContact().getPhone())
                    .email(storeDto.getContact().getEmail())
                    .build();

            store.setContact(contact);
        }
        Store updatedStore = storeRepository.save(store);

        return StoreMapper.toDTO(updatedStore);
    }

    @Override
    public void deleteStore(UUID id) throws UserException {
        Store store = getStoreByAdmin();
        storeRepository.delete(store);
    }

    @Override
    public StoreDto getStoreByEmployee() throws UserException {
        User currentUser =  Optional.ofNullable(userService.getCurrentUser())
                .orElseThrow(() -> new UserException("You dont have permission to access this store!"));

        return StoreMapper.toDTO(currentUser.getStore());
    }

    @Override
    public StoreDto moderateStore(UUID id, StoreStatus status) throws StoreException {
        var store = storeRepository.findById(id)
                .orElseThrow(() -> new StoreException("Store not found!"));

        store.setStatus(status);
        Store updatedStore = storeRepository.save(store);

        return StoreMapper.toDTO(updatedStore);
    }
}
