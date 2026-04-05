package com.cyber.cyber.pos.system.controller;

import com.cyber.cyber.pos.system.Models.User;
import com.cyber.cyber.pos.system.configuration.JwtConstant;
import com.cyber.cyber.pos.system.domian.StoreStatus;
import com.cyber.cyber.pos.system.exception.StoreException;
import com.cyber.cyber.pos.system.exception.UserException;
import com.cyber.cyber.pos.system.mapper.StoreMapper;
import com.cyber.cyber.pos.system.payload.dto.StoreDto;
import com.cyber.cyber.pos.system.payload.response.ApiResponse;
import com.cyber.cyber.pos.system.service.Implementation.StoreService;
import com.cyber.cyber.pos.system.service.Implementation.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/stores")
@RequiredArgsConstructor
public class StoreController {
    private final StoreService storeService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<StoreDto> createStore(
            @RequestBody StoreDto storeDto,
            @RequestHeader(JwtConstant.JWT_Header) String jwtToken
    ) throws UserException {
        User user = userService.getUserFromJwtToken(jwtToken);
        return ResponseEntity.ok(storeService.createStore(storeDto, user));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreDto> getStoreById(
            @RequestHeader(JwtConstant.JWT_Header) String jwtToken,
            @PathVariable UUID id
    ) throws StoreException {
        return ResponseEntity.ok(storeService.getStoreById(id));
    }

    @GetMapping("/")
    public ResponseEntity<List<StoreDto>> getAllStores(
            @RequestHeader(JwtConstant.JWT_Header) String jwtToken
    ) {
        return ResponseEntity.ok(storeService.getAllStores());
    }

    @GetMapping("/admin")
    public ResponseEntity<StoreDto> getStoreByAdmin(
            @RequestHeader(JwtConstant.JWT_Header) String jwtToken
    ) throws UserException {
        return ResponseEntity.ok(StoreMapper.toDTO(storeService.getStoreByAdmin()));
    }

    @GetMapping("/employee")
    public ResponseEntity<StoreDto> getStoreByEmployee(
            @RequestHeader(JwtConstant.JWT_Header) String jwtToken
    ) throws UserException {
        return ResponseEntity.ok(storeService.getStoreByEmployee());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StoreDto> updateStore(
            @PathVariable UUID id,
            @RequestBody StoreDto storeDto
    ) throws UserException {

        return ResponseEntity.ok(storeService.updateStore(id, storeDto));
    }

    @PutMapping("/{id}/moderate")
    public ResponseEntity<StoreDto> updateStore(
            @PathVariable UUID id,
            @RequestParam StoreStatus status
    ) throws StoreException {

        return ResponseEntity.ok(storeService.moderateStore(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteStore(
            @PathVariable UUID id
    ) throws UserException {

        storeService.deleteStore(id);

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Delete store successfully");

        return ResponseEntity.ok(apiResponse);
    }
}
