package com.youthwise.site.controller;

import com.youthwise.site.dto.OtpRequest;
import com.youthwise.site.dto.UserRegistrationRequest;
import com.youthwise.site.model.Cause;
import com.youthwise.site.model.Role;
import com.youthwise.site.model.User;
import com.youthwise.site.repository.CauseRepository;
import com.youthwise.site.repository.RoleRepository;
import com.youthwise.site.repository.UserRepository;
import com.youthwise.site.service.MailService;
import com.youthwise.site.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class RegistrationController {

    private final UserRepository userRepository;
    private final CauseRepository causeRepository;
    private final RoleRepository roleRepository;
    private final OtpService otpService;
    private final MailService mailService;

    // Temp storage for unverified user info
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegistrationRequest request) {

        // Check if user already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already registered.");
        }

        // Fetch Cause and Role
        Cause cause = causeRepository.findById(request.getCauseId())
                .orElseThrow(() -> new RuntimeException("Cause not found"));
        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        // Save user as unverified
        User newUser = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .securityQuestion(request.getSecurityQuestion())
                .securityAnswer(request.getSecurityAnswer())
                .password(request.getPassword()) // TODO: encrypt
                .verified(false) // Not verified yet
                .cause(cause)
                .role(role)
                .build();

        userRepository.save(newUser);

        return ResponseEntity.ok("User registered. Please verify your email.");
    }

    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestBody OtpRequest request) {
        String value = request.value(); // this is email or phone
        if (value == null || value.isBlank()) {
            return ResponseEntity.badRequest().body("Email or phone is required.");
        }

        String otp = otpService.generateOtp(value);

        if ("email".equalsIgnoreCase(request.method())) {
            mailService.sendOtp(value, otp);
        } else if ("phone".equalsIgnoreCase(request.method())) {
            // TODO: SMS
        } else {
            return ResponseEntity.badRequest().body("Invalid OTP method.");
        }

        return ResponseEntity.ok("OTP sent successfully to " + value);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestParam String email, @RequestParam String otp) {

        boolean verified = otpService.verifyOtp(email, otp);
        if (!verified) {
            return ResponseEntity.badRequest().body("Invalid or expired OTP.");
        }

        // Update user as verified
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found."));

        user.setVerified(true);
        userRepository.save(user);

        return ResponseEntity.ok("Email verified. Account is now active.");
    }
}
