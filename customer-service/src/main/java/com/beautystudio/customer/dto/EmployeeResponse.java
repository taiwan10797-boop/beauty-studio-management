
package com.beautystudio.customer.dto;

import java.time.LocalDateTime;
import java.util.Set;

public class EmployeeResponse {

    private Long id;
    private String username;
    private String displayName;
    private Boolean enabled;
    private Set<String> roles;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public EmployeeResponse(
            Long id,
            String username,
            String displayName,
            Boolean enabled,
            Set<String> roles,
            LocalDateTime createdAt,
            LocalDateTime updatedAt) {

        this.id = id;
        this.username = username;
        this.displayName = displayName;
        this.enabled = enabled;
        this.roles = roles;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getDisplayName() { return displayName; }
    public Boolean getEnabled() { return enabled; }
    public Set<String> getRoles() { return roles; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
