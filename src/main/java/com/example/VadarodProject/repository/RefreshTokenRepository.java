package com.example.VadarodProject.repository;

import com.example.VadarodProject.entity.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByUser_Username(String username);
    Optional<RefreshToken> findByToken(String token);
}
