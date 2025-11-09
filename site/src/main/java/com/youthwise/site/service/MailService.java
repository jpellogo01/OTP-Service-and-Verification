package com.youthwise.site.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class MailService {

    @Value("${brevo.api.key}")
    private String apiKey;

    @Value("${brevo.sender}")
    private String senderEmail;

    private static final String API_URL = "https://api.brevo.com/v3/smtp/email";

    public void sendOtp(String to, String otp) {
        RestTemplate restTemplate = new RestTemplate();
        ObjectMapper mapper = new ObjectMapper();

        // Build payload
        Map<String, String> sender = Map.of("name", "YouthWise", "email", senderEmail);
        Map<String, String> recipient = Map.of("email", to);
        Map<String, Object> payload = Map.of(
                "sender", sender,
                "to", List.of(recipient),
                "subject", "Your YouthWise OTP Code",
                "htmlContent", "<h3>Your OTP Code:</h3><h1>" + otp + "</h1>"
        );

        try {
            String jsonPayload = mapper.writeValueAsString(payload);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("api-key", apiKey);

            HttpEntity<String> request = new HttpEntity<>(jsonPayload, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(API_URL, request, String.class);

            if (!response.getStatusCode().is2xxSuccessful()) {
                System.err.println("Failed to send email. Status: " + response.getStatusCode());
                System.err.println("Response body: " + response.getBody());
                throw new RuntimeException("Failed to send email.");
            }

            System.out.println("OTP email sent successfully to " + to);

        } catch (HttpClientErrorException e) {
            // Capture Brevo API errors, including 401
            System.err.println("HTTP Status: " + e.getStatusCode());
            System.err.println("Response body: " + e.getResponseBodyAsString());
            throw new RuntimeException("Failed to send OTP email due to client error: " + e.getStatusCode(), e);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send OTP email", e);
        }
    }
}
