
package com.beautystudio.customer.service;

import com.beautystudio.security.entity.Role;
import com.beautystudio.security.entity.User;
import com.beautystudio.customer.repository.RoleRepository;
import com.beautystudio.security.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Component
public class AdminInitializer implements ApplicationRunner {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username:}")
    private String adminUsername;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Value("${app.admin.display-name:系統管理員}")
    private String displayName;

    public AdminInitializer(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {

        // 已有管理員帳號就不重複建立
        if (adminUsername != null
        && !adminUsername.isBlank()
        && userRepository.existsByUsername(adminUsername)) {
            System.out.println("管理員帳號已存在，略過初始化。");
            return;
        }

        // 必須提供初始化帳號與密碼
        if (adminUsername == null || adminUsername.isBlank()
                || adminPassword == null || adminPassword.isBlank()) {

            System.out.println("尚未設定管理員初始化資訊，略過建立。");
            return;
        }

        // 查詢 ADMIN 角色
        Role adminRole = roleRepository.findByRoleName("ADMIN")
                .orElseThrow(() ->
                        new IllegalStateException("找不到 ADMIN 角色，請先確認 roles 資料表。"));

        // 建立管理員
        User admin = new User();
        admin.setUsername(adminUsername);
        admin.setPassword(passwordEncoder.encode(adminPassword));
        admin.setDisplayName(displayName);
        admin.setEnabled(true);
        admin.setRoles(Set.of(adminRole));

        userRepository.save(admin);

        System.out.println("管理員帳號初始化完成。");
    }
}
