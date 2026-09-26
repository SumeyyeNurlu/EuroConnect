package com.euroconnect.core_banking_service.entity;

import jakarta.persistence.*; // ORM and Database Mapping
import lombok.*; // Automatic getters/setters/constructors
import java.time.LocalDateTime;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name cannot be blank")
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank(message = "Last name cannot be blank")
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Password cannot be blank")
    @Column(name = "password", nullable = false)
    private String password;

    @NotBlank(message = "Role cannot be blank")
    @Column(name = "role", nullable = false)
    @Builder.Default
    private String role = "ROLE_USER";

    // createdAt is timestamp for when the user was created, and is set automatically when the entity is persisted for the first time
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // one user can have multiple accounts (one-to-many relationship)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("user")
    private List<Account> accounts;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}