package com.example.VadarodProject.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class JwtAuthentificationResponse {
    private String accessToken;
    private String refreshToken;
}
