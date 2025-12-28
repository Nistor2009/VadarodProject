package com.example.VadarodProject.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name = "refreshToken", schema = "work")
@ToString
@Getter
@Setter
public class RefreshToken {
    @Id
    @SequenceGenerator(name = "refreshTokenSequence", sequenceName = "s_refreshToken", allocationSize = 1, schema = "work")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "refreshTokenSequence")
    private Long id;
    private String token;
    @OneToOne
    @JoinColumn
    private User user;
    private LocalDateTime expiresAt;
}
