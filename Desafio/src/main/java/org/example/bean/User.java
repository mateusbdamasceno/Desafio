package org.example.bean;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue
    public Long id;

    @Column(unique = true)
    public String username;

    public String password;

    @Enumerated(EnumType.STRING)
    public RoleEnum role;
}
