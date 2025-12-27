package com.example.VadarodProject.service;

import com.example.VadarodProject.entity.RefreshToken;
import com.example.VadarodProject.entity.User;
import com.example.VadarodProject.model.JwtAuthentificationResponse;
import com.example.VadarodProject.repository.RefreshTokenRepository;
import com.example.VadarodProject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService{
    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    private final JwtService jwtService;

    @Value("${jwt.refresh-token.lifeTime}")
    private Long lifeTime;

    public JwtAuthentificationResponse refresh(String token){
        Optional<RefreshToken> optionalRefreshToken = refreshTokenRepository.findByToken(token);
        RefreshToken refreshToken;
        if (optionalRefreshToken.isEmpty()) {
            throw new RuntimeException("Токен не валиден");
        } else {
            refreshToken = optionalRefreshToken.get();
            if (refreshToken.getExpiresAt().isBefore(LocalDateTime.now())) {
                throw new RuntimeException("Токен просрочен");
            }
        }
        User user = refreshToken.getUser();
        String jwt = jwtService.generateToken(user);
        String newRefreshToken = UUID.randomUUID().toString();
        refreshToken.setToken(newRefreshToken);
        refreshToken.setExpiresAt(LocalDateTime.now().plusMinutes(lifeTime));
        refreshTokenRepository.save(refreshToken);
        JwtAuthentificationResponse jwtAuthentificationResponse = new JwtAuthentificationResponse();
        jwtAuthentificationResponse.setAccessToken(jwt);
        jwtAuthentificationResponse.setRefreshToken(newRefreshToken);
        return jwtAuthentificationResponse;
    }

    public String generateRefreshToken(String username){
      Optional<RefreshToken> optionalRefreshToken = refreshTokenRepository.findByUser_Username(username);
        RefreshToken refreshToken;
        if (optionalRefreshToken.isEmpty()) {
            User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Пользователь " + username + " не найден"));
            refreshToken = new RefreshToken();
            refreshToken.setUser(user);
        } else {
            refreshToken = optionalRefreshToken.get();
        }
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpiresAt(LocalDateTime.now().plusMinutes(lifeTime));
        return refreshTokenRepository.save(refreshToken).getToken();
    }
}
