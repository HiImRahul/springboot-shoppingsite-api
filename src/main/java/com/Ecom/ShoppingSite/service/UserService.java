package com.Ecom.ShoppingSite.service;

import com.Ecom.ShoppingSite.dto.LoginValidatedData;
import com.Ecom.ShoppingSite.dto.OtpVerificationRequest;
import com.Ecom.ShoppingSite.dto.UserSignupRequest;
import com.Ecom.ShoppingSite.model.UserModel;
import com.Ecom.ShoppingSite.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public LoginValidatedData validateUser(String identifier, String password) {

        UserModel user = null;

        if(identifier.contains("@")) {
            user = userRepository.findByEmail(identifier).orElse(null);
        }
        else if (identifier.matches("\\d{10}")) {
            user = userRepository.findByPhoneNumber(identifier).orElse(null);
        }
        else {
            user = userRepository.findByUsername(identifier).orElse(null);
        }

        if (user == null) {
            return new LoginValidatedData("User not found", null);
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return new LoginValidatedData("User not found", null);
        }

        if (!user.isVerified()) {
            return new LoginValidatedData("User not verified", null);
        }

        return new LoginValidatedData("Login successful", user);

    }

    public UserModel createUser(UserSignupRequest request) {

        UserModel newUser = UserModel.builder()
                .username(request.getUserName())
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .role("USER")
                .isVerified(false)
                .build();

        return userRepository.save(newUser);
    }

    public UserModel isVerified(OtpVerificationRequest request) {
        UserModel user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + request.getEmail()));
        user.setVerified(true);
        return userRepository.save(user);
    }
}
