package com.youthwise.site.service;

import com.youthwise.site.model.OtpToken;
import com.youthwise.site.repository.OtpTokenRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpTokenRepository otpTokenRepository;

    // Generate OTP and save to DB
    @Transactional
    public String generateOtp(String email) {
        String otp = String.valueOf((int) (Math.random() * 900000) + 100000);
        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(5);

        // Remove previous OTP if exists
        otpTokenRepository.deleteByEmail(email);

        OtpToken token = OtpToken.builder()
                .email(email)
                .otp(otp)
                .expiresAt(expiresAt)
                .build();

        otpTokenRepository.save(token);
        return otp;
    }

    // Verify OTP from DB
    @Transactional
    public boolean verifyOtp(String email, String otp) {
        Optional<OtpToken> tokenOpt = otpTokenRepository.findByEmail(email);

        if (tokenOpt.isEmpty()) return false;

        OtpToken token = tokenOpt.get();

        // Check expiry
        if (token.getExpiresAt().isBefore(LocalDateTime.now())) {
            otpTokenRepository.delete(token); // remove expired OTP
            return false;
        }

        boolean valid = token.getOtp().equals(otp);

        if (valid) {
            otpTokenRepository.delete(token); // remove OTP after successful verification
        }

        return valid;
    }

    // Optional: Resend OTP
    public String resendOtp(String email) {
        return generateOtp(email);
    }
}
