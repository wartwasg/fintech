package com.fintech.fintech.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegistrationModel{
    @NotBlank
    @Pattern(regexp = "^\\+255(7[0-9]{8}|6[0-9]{8})$", message = "Invalid phone number")
    private String phone;
    @NotBlank
    @Size(min = 6, max = 20,message = "The password should be more than 6 characters")
    private String password;
    private String confirmPassword;
}
