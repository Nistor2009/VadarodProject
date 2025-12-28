package com.example.VadarodProject.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class AuthentificationRequest {
    private String username;
    private String password;
}
