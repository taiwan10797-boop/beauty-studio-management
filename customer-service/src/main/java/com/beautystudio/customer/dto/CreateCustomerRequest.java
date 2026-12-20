package com.beautystudio.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class CreateCustomerRequest {

    @NotBlank(message = "顧客姓名不能空白")
    @Size(max = 100, message = "顧客姓名不能超過100個字")
    private String name;

    @NotBlank(message = "電話不能空白")
    @Size(max = 20, message = "電話不能超過20個字")
    private String phone;

    @Email(message = "Email格式不正確")
    @Size(max = 150, message = "Email不能超過150個字")
    private String email;

    @PastOrPresent(message = "生日不能是未來日期")
    private LocalDate birthday;

    private String notes;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
