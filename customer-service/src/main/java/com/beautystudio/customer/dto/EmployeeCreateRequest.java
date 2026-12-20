
package com.beautystudio.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Set;

public class EmployeeCreateRequest {

    @NotBlank(message = "帳號不可空白")
    @Size(max = 50, message = "帳號最多 50 個字元")
    private String username;

    @NotBlank(message = "密碼不可空白")
    @Size(min = 8, max = 72, message = "密碼長度須為 8 至 72 個字元")
    private String password;

    @NotBlank(message = "員工姓名不可空白")
    @Size(max = 100, message = "姓名最多 100 個字元")
    private String displayName;

    private Set<String> roles;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}
