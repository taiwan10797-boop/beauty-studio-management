package com.beautystudio.customer.service;

import com.beautystudio.customer.dto.CreateUserRequest;
import com.beautystudio.customer.dto.UpdateUserRequest;
import com.beautystudio.customer.dto.UserResponse;
import com.beautystudio.customer.dto.ResetPasswordRequest;

import com.beautystudio.security.entity.Role;
import com.beautystudio.security.entity.User;

import com.beautystudio.customer.exception.DuplicateUsernameException;
import com.beautystudio.customer.exception.ResourceNotFoundException;

import com.beautystudio.customer.repository.RoleRepository;
import com.beautystudio.security.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ==============================
    // 查詢所有員工
    // ==============================
    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {

        return userRepository.findAllByOrderByIdAsc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // ==============================
    // 根據 ID 查詢員工
    // ==============================
    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {

        User user = findUser(id);

        return toResponse(user);
    }

    // ==============================
    // 新增員工
    // ==============================
    public UserResponse create(CreateUserRequest request) {

        String username = request.username().trim();

        if (userRepository.existsByUsername(username)) {
            throw new DuplicateUsernameException(
                    "此員工帳號已存在：" + username
            );
        }

        Set<Role> roles = resolveRoles(request.roles());

        User user = new User();

        user.setUsername(username);

        user.setPassword(
                passwordEncoder.encode(request.password())
        );

        user.setDisplayName(request.displayName().trim());
        user.setEnabled(true);
        user.setRoles(roles);

        User savedUser = userRepository.save(user);

        return toResponse(savedUser);
    }

    // ==============================
    // 修改員工
    // ==============================
    public UserResponse update(Long id, UpdateUserRequest request) {

        User user = findUser(id);

        Set<Role> newRoles = request.roles() != null
                ? resolveRoles(request.roles())
                : user.getRoles();

        boolean currentlyAdmin = isAdmin(user);

        boolean willBeAdmin = newRoles.stream()
                .anyMatch(role ->
                        "ADMIN".equals(role.getRoleName()));

        boolean willBeDisabled =
                Boolean.FALSE.equals(request.enabled());

        if (currentlyAdmin
                && user.isEnabled()
                && (!willBeAdmin || willBeDisabled)) {

            ensureAnotherActiveAdminExists();
        }

        user.setDisplayName(request.displayName().trim());

        if (request.password() != null
                && !request.password().isBlank()) {

            user.setPassword(
                    passwordEncoder.encode(request.password())
            );
        }

        if (request.enabled() != null) {
            user.setEnabled(request.enabled());
        }

        if (request.roles() != null) {
            user.setRoles(newRoles);
        }

        User updatedUser = userRepository.save(user);

        return toResponse(updatedUser);
    }

    // ==============================
    // ADMIN 重設員工密碼
    // ==============================
    public UserResponse resetPassword(
            Long id,
            ResetPasswordRequest request) {

        User user = findUser(id);

        user.setPassword(
                passwordEncoder.encode(request.newPassword())
        );

        User updatedUser = userRepository.save(user);

        return toResponse(updatedUser);
    }

    // ==============================
    // 停用員工帳號
    // ==============================
    public UserResponse disable(Long id) {

        User user = findUser(id);

        if (!user.isEnabled()) {
            return toResponse(user);
        }

        if (isAdmin(user)) {
            ensureAnotherActiveAdminExists();
        }

        user.setEnabled(false);

        User updatedUser = userRepository.save(user);

        return toResponse(updatedUser);
    }

    // ==============================
    // ADMIN 重新啟用員工
    // ==============================
    public UserResponse enable(Long id) {

        User user = findUser(id);

        if (user.isEnabled()) {
            return toResponse(user);
        }

        user.setEnabled(true);

        User updatedUser = userRepository.save(user);

        return toResponse(updatedUser);
    }

    // ==============================
    // 判斷是否具有 ADMIN 角色
    // ==============================
    private boolean isAdmin(User user) {

        return user.getRoles()
                .stream()
                .anyMatch(role ->
                        "ADMIN".equals(role.getRoleName()));
    }

    // ==============================
    // 確認至少還有一位啟用中的 ADMIN
    // ==============================
    private void ensureAnotherActiveAdminExists() {

        long enabledAdmins =
                userRepository.countByEnabledTrueAndRoles_RoleName("ADMIN");

        if (enabledAdmins <= 1) {
            throw new IllegalStateException(
                    "系統至少必須保留一位啟用中的管理員"
            );
        }
    }

    // ==============================
    // 取得員工
    // ==============================
    private User findUser(Long id) {

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "找不到員工 ID：" + id
                        ));
    }

    // ==============================
    // 驗證並取得角色
    // ==============================
    private Set<Role> resolveRoles(Set<String> roleNames) {

        if (roleNames == null || roleNames.isEmpty()) {
            throw new IllegalArgumentException(
                    "至少必須指定一個角色"
            );
        }

        return roleNames.stream()
                .map(String::trim)
                .map(roleName ->
                        roleRepository.findByRoleName(roleName)
                                .orElseThrow(() ->
                                        new IllegalArgumentException(
                                                "不存在的角色：" + roleName
                                        )))
                .collect(Collectors.toSet());
    }

    // ==============================
    // Entity 轉換成 Response DTO
    // ==============================
    private UserResponse toResponse(User user) {

        Set<String> roleNames = user.getRoles()
                .stream()
                .map(Role::getRoleName)
                .collect(Collectors.toSet());

        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getDisplayName(),
                user.getEnabled(),
                roleNames,
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}