package com.example.VadarodProject.service;

import com.example.VadarodProject.entity.User;
import com.example.VadarodProject.mapper.UserMapper;
import com.example.VadarodProject.model.AuthentificationRequest;
import com.example.VadarodProject.model.JwtAuthentificationResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class SignService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailService;
    private final RefreshTokenService refreshTokenService;

    private final UserService userService;

    private final UserMapper userMapper;

    public JwtAuthentificationResponse signIn(AuthentificationRequest createRequest) {
        UserDetails user = userDetailService.loadUserByUsername(createRequest.getUsername());
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                createRequest.getUsername(),
                createRequest.getPassword(),
                user.getAuthorities()
        );
        authenticationManager.authenticate(authToken);
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authToken);
        String jwt = jwtService.generateToken(user);
        String refreshToken = refreshTokenService.generateRefreshToken(user.getUsername());
        JwtAuthentificationResponse jwtAuthentificationResponse = new JwtAuthentificationResponse();
        jwtAuthentificationResponse.setAccessToken(jwt);
        jwtAuthentificationResponse.setRefreshToken(refreshToken);
        return jwtAuthentificationResponse;
    }

    public JwtAuthentificationResponse signUp(AuthentificationRequest createRequest) {
        User user = userMapper.toEntity(userService.addUser(userMapper.AuthentificationRequestToDto(createRequest)));
        String refreshToken = refreshTokenService.generateRefreshToken(user.getUsername());
        JwtAuthentificationResponse jwtAuthentificationResponse = new JwtAuthentificationResponse();
        jwtAuthentificationResponse.setAccessToken(jwtService.generateToken(user));
        jwtAuthentificationResponse.setRefreshToken(refreshToken);
        return jwtAuthentificationResponse;
    }
}
