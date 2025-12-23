package com.example.VadarodProject.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class UserDto {
    private Long id;
    @NotBlank(message = "Придумайте логин")
    private String username;
    @NotBlank(message = "Заполните пароль")
    private String password;
    private List<String> roles;
}
