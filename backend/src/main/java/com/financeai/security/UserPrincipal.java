package com.financeai.security;

import com.financeai.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Getter
@AllArgsConstructor
public class UserPrincipal implements UserDetails {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String password;

    private boolean enabled;

    private boolean accountNonLocked;

    private Collection<? extends GrantedAuthority> authorities;

    /**
     * Creates UserPrincipal from User Entity
     */
    public static UserPrincipal create(User user) {

        return new UserPrincipal(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPassword(),
                user.isEnabled(),
                user.isAccountNonLocked(),
                Collections.singletonList(
                        new SimpleGrantedAuthority(
                                user.getRole().name()
                        )
                )
        );
    }

    /**
     * Username used by Spring Security.
     * In this application, email acts as the username.
     */
    @Override
    public String getUsername() {
        return email;
    }

    /**
     * Password used for authentication.
     */
    @Override
    public String getPassword() {
        return password;
    }

    /**
     * User Authorities (Roles)
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    /**
     * Account Expiration
     */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /**
     * Account Locked
     */
    @Override
    public boolean isAccountNonLocked() {
        return accountNonLocked;
    }

    /**
     * Credentials Expiration
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    /**
     * Account Enabled
     */
    @Override
    public boolean isEnabled() {
        return enabled;
    }

}