package com.prepc1_labs7.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank
    @Pattern(regexp = ".*[A-Z].*", message = "El nombre debe tener al menos una letra mayúscula")
    private String firstName;

    @Column(nullable = false)
    @NotBlank
    @Pattern(regexp = ".*[A-Z].*", message = "El apellido debe tener al menos una letra mayúscula")
    private String lastName;

    @Column(nullable = false, unique = true)
    @NotBlank
    @Email(message = "Email debe ser válido")
    private String email;

    @Column(nullable = false)
    @NotBlank
    @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d).+$", message = "La contraseña debe tener al menos 1 letra y 1 número")
    private String password;

    // ===== UserDetails methods (Spring Security) =====

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList(); // Sin roles por ahora
    }

    @Override
    public String getUsername() {
        return email; // email como username
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}