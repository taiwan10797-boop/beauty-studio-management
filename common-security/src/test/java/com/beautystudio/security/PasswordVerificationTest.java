
package com.beautystudio.security;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PasswordVerificationTest {

    @Test
    void shouldMatchAdminPasswordFromDatabase() {

        String rawPassword = System.getenv("ADMIN_TEST_PASSWORD");
        String storedHash = System.getenv("ADMIN_TEST_HASH");

        assertTrue(
            rawPassword != null && !rawPassword.isBlank(),
            "沒有提供測試密碼"
        );

        assertTrue(
            storedHash != null && !storedHash.isBlank(),
            "沒有提供資料庫密碼雜湊"
        );

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        assertTrue(
            encoder.matches(rawPassword, storedHash),
            "管理員密碼與資料庫雜湊不匹配"
        );
    }
}
