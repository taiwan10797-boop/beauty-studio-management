package com.beautystudio.customer.controller;

import com.beautystudio.customer.dto.CreateUserRequest;
import com.beautystudio.customer.dto.UpdateUserRequest;
import com.beautystudio.customer.dto.UserResponse;
import com.beautystudio.customer.dto.ResetPasswordRequest;
import com.beautystudio.customer.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 查詢所有員工
    @GetMapping
    public List<UserResponse> findAll() {
        return userService.findAll();
    }

    // 查詢單一員工
    @GetMapping("/{id}")
    public UserResponse findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    // 新增員工
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(
            @Valid @RequestBody CreateUserRequest request) {

        return userService.create(request);
    }

    // 修改員工
    @PutMapping("/{id}")
    public UserResponse update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request) {

        return userService.update(id, request);
    }

    // ADMIN 重設員工密碼
    @PatchMapping("/{id}/reset-password")
    public UserResponse resetPassword(
            @PathVariable Long id,
            @Valid @RequestBody ResetPasswordRequest request) {

        return userService.resetPassword(id, request);
    }

    // ADMIN 停用員工
    @PatchMapping("/{id}/disable")
    public UserResponse disable(@PathVariable Long id) {
        return userService.disable(id);
    }

    // ADMIN 重新啟用員工
    @PatchMapping("/{id}/enable")
    public UserResponse enable(@PathVariable Long id) {
        return userService.enable(id);
    }
}