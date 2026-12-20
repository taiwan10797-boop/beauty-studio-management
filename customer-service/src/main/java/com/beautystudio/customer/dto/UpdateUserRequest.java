package com.beautystudio.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record UpdateUserRequest(

    @NotBlank(message = "員工姓名不可為空")
    @Size(max = 100, message = "員工姓名不可超過 100 個字元")
    String displayName,

    @Size(min = 8, max = 100, message = "密碼長度必須為 8 至 100 個字元")
    String password,

    Boolean enabled,

    Set<String> roles

) {}
