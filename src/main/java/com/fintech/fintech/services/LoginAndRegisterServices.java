package com.fintech.fintech.services;

import com.fintech.fintech.errors.InvalidPassword;
import com.fintech.fintech.errors.PasswordsDoesNotMatch;
import com.fintech.fintech.errors.UserAlreadyExists;
import com.fintech.fintech.errors.UserNotFound;
import com.fintech.fintech.models.LoginModel;
import com.fintech.fintech.models.RegistrationModel;
import com.fintech.fintech.models.CustomResponseBody;
import com.fintech.fintech.models.User;
import com.fintech.fintech.repositories.UserRepository;
import com.fintech.fintech.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginAndRegisterServices {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginAndRegisterServices(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }
    public User loadUser(String phone){
        return userRepository.getUserByPhone(phone);
    }
    public void createUser(User user){
        userRepository.save(user);
    }
    public CustomResponseBody loginUser(LoginModel loginModel){
        User user = loadUser(loginModel.getPhone());
        if (user == null)throw new UserNotFound("User not found");
        if(!(passwordEncoder.matches(loginModel.getPassword(), user.getPassword())))throw new InvalidPassword("Invalid Password");
        return new CustomResponseBody(jwtUtil.generateToken(loginModel.getPhone()),"Succesful Login","success");
    }
    public CustomResponseBody registerUser(RegistrationModel  registrationModel){
        User user = loadUser(registrationModel.getPhone());
        if(user == null) {
            if(registrationModel.getPassword().equals(registrationModel.getConfirmPassword())){
                createUser(new User(registrationModel.getPhone(),passwordEncoder.encode(registrationModel.getPassword())));
                return new CustomResponseBody("token will be offered after login","You have registered Successful","success");
            }
            else {
                throw new PasswordsDoesNotMatch("Confirm Password And Password Does Not Match");
            }
        }
        else {
            throw new UserAlreadyExists("User already exists");
        }
    }
}
