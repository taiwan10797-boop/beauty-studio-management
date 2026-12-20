
package com.beautystudio.customer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    // 設定 Customer Service API 安全驗證
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationProvider authenticationProvider) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            // 使用 common-security 提供的認證機制
            .authenticationProvider(authenticationProvider)

            .authorizeHttpRequests(auth -> auth

                // Swagger 文件開放瀏覽
                .requestMatchers(
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/v3/api-docs/**"
                ).permitAll()

                // 健康檢查開放
                .requestMatchers("/actuator/health").permitAll()

                // 所有 API 必須登入
                .requestMatchers("/api/**").authenticated()

                // 其他請求也必須登入
                .anyRequest().authenticated()
            )

            // 使用 HTTP Basic 驗證
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
