package com.Ecom.ShoppingSite.controller;

import com.Ecom.ShoppingSite.config.JwtUtil;
import com.Ecom.ShoppingSite.dto.ApiResponse;
import com.Ecom.ShoppingSite.dto.OtpVerificationRequest;
import com.Ecom.ShoppingSite.dto.UserLoginRequest;
import com.Ecom.ShoppingSite.dto.UserSignupRequest;
import com.Ecom.ShoppingSite.model.UserModel;
import com.Ecom.ShoppingSite.service.EmailService;
import com.Ecom.ShoppingSite.service.OtpService;
import com.Ecom.ShoppingSite.service.SmsService;
import com.Ecom.ShoppingSite.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private OtpService otpService;

    @Autowired
    private SmsService smsService;

    @PostMapping("/sign-up")
    public ResponseEntity<ApiResponse> signup(@Valid @RequestBody UserSignupRequest request) {

        String otp = otpService.generateOtp(request.getEmail());
        emailService.sendOtpMail(request.getEmail(), otp);
        //smsService.sendOtpSms("+91 " + request.getPhoneNumber(), otp);

        UserModel user = userService.createUser(request);

        return ResponseEntity.ok(
                ApiResponse.builder()
                        .hasError(false)
                        .errorCode(-1)
                        .message("User Registered Successfully")
                        .response(user)
                        .build()
        );
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse> verifyotp (@RequestBody OtpVerificationRequest request) {
        try {
            boolean isValid = otpService.validateOtp(request.getEmail(), request.getEmailOtp());
            if (isValid) {
                UserModel User = userService.isVerified(request);
                return ResponseEntity.ok(
                        ApiResponse.builder()
                                .hasError(false)
                                .errorCode(-1)
                                .message("Verification Success")
                                .debugMessage(null)
                                .response(null)
                                .build()
                );
            } else {
                return ResponseEntity.ok(
                        ApiResponse.builder()
                                .hasError(true)
                                .errorCode(1002)
                                .message("Verification failed")
                                .debugMessage(null)
                                .response(null)
                                .build()
                );
            }
        } catch (Exception e) {
            return ResponseEntity.status(200).body(
                    ApiResponse.builder()
                            .hasError(true)
                            .errorCode(1002)
                            .message(e.getMessage())
                            .debugMessage(null)
                            .response(null)
                            .build()
            );
        }
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@Valid @RequestBody UserLoginRequest request) {

        UserModel user = userService.validateUser(request.getUserName(), request.getPassword());

        if (user == null) {
            return ResponseEntity.ok(
                    ApiResponse.builder()
                            .hasError(true)
                            .errorCode(1004)
                            .message("Invalid username or password")
                            .debugMessage(null)
                            .response(null)
                            .build()
            );
        }
        String token = JwtUtil.generateToken(user.getUsername());
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .hasError(false)
                        .errorCode(-1)
                        .message("Login Successfully")
                        .debugMessage(null)
                        .response(token)
                        .build()
        );
    }
}