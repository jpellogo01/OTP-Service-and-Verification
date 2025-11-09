package com.youthwise.site.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegistrationRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String securityQuestion;
    private String securityAnswer;
    private String password;
    private Long causeId;
    private Long roleId;
}
