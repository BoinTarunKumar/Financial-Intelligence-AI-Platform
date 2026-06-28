package com.financeai.dto;

import com.financeai.entity.Role;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private Role role;

    private boolean enabled;

    private boolean accountNonLocked;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}