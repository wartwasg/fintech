package com.fintech.fintech.controllers;

import com.fintech.fintech.errors.InvalidCredentials;
import com.fintech.fintech.models.LoginModel;
import com.fintech.fintech.models.RegistrationModel;
import com.fintech.fintech.models.CustomResponseBody;
import com.fintech.fintech.services.LoginAndRegisterServices;
import jakarta.validation.Valid;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/user/")
public class LoginAndRegisterController {

    private final LoginAndRegisterServices loginAndRegisterServices;

    public LoginAndRegisterController(LoginAndRegisterServices loginAndRegisterServices) {
        this.loginAndRegisterServices = loginAndRegisterServices;
    }

    @PostMapping("/login")
    public CustomResponseBody login(@Valid @RequestBody LoginModel loginModel, Errors errors) {
        if(errors.hasErrors()) throw new InvalidCredentials("Invalid phone number Or Password");
        return loginAndRegisterServices.loginUser(loginModel);
    }
    @PostMapping("/register")
    public CustomResponseBody register(@Valid @RequestBody RegistrationModel registrationModel, Errors errors) {
             if(errors.hasErrors()) throw new InvalidCredentials("Invalid phone number Or Password");
             return loginAndRegisterServices.registerUser(registrationModel);
        }
}
