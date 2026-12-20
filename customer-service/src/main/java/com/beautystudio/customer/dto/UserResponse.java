package com.beautystudio.customer.dto;

import java.time.LocalDateTime;
import java.util.Set;

public record UserResponse(

    Long id,

    String username,

    String displayName,

    Boolean enabled,

    Set<String> roles,

    LocalDateTime createdAt,

    LocalDateTime updatedAt

) {}