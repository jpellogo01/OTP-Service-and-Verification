package com.youthwise.site.service;

import com.youthwise.site.model.User;
import com.youthwise.site.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UserRepository userRepository;

    /**
     * Authenticate user by email and plaintext password.
     * Checks if user exists, is verified, and password matches.
     */
    public User login(String email, String password) throws Exception {
        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isEmpty()) {
            throw new Exception("Invalid email or password");
        }

        User user = userOpt.get();

        if (!user.isVerified()) {
            throw new Exception("Account is not verified. Please check your email for OTP.");
        }

        if (!user.getPassword().equals(password)) {
            throw new Exception("Invalid email or password");
        }

        return user;
    }
}
