package com.beautystudio.customer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ResetPasswordRequest(

    @NotBlank(message = "新密碼不可為空")
    @Size(min = 8, max = 100, message = "密碼長度必須為 8 至 100 個字元")
    String newPassword

) {}