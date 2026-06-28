package com.financeai.dto;

import com.financeai.entity.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {

    private String token;

    private Long userId;

    private String firstName;

    private String lastName;

    private String email;

    private Role role;

    private String accessToken;

    private String tokenType;

    private Long expiresIn;

}