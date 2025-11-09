package com.youthwise.site.controller;

import com.youthwise.site.model.User;
import com.youthwise.site.service.LoginService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            User user = loginService.login(request.getEmail(), request.getPassword());
            // Return user info without password
            return ResponseEntity.ok(new LoginResponse(
                    user.getId(),
                    user.getEmail(),
                    user.getFirstName(),
                    user.getLastName()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    // DTO for login request
    @Setter
    @Getter
    public static class LoginRequest {
        private String email;
        private String password;

    }

    // DTO for login response
        public record LoginResponse(Long id, String email, String firstName, String lastName) {

    }
}
