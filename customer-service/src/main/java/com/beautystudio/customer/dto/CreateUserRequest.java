package com.beautystudio.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record CreateUserRequest(

    @NotBlank(message = "帳號不可為空")
    @Size(min = 4, max = 50, message = "帳號長度必須為 4 至 50 個字元")
    String username,

    @NotBlank(message = "密碼不可為空")
    @Size(min = 8, max = 100, message = "密碼長度必須為 8 至 100 個字元")
    String password,

    @NotBlank(message = "員工姓名不可為空")
    @Size(max = 100, message = "員工姓名不可超過 100 個字元")
    String displayName,

    Set<String> roles

) {}