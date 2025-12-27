package com.example.VadarodProject.controller;

import com.example.VadarodProject.model.AuthentificationRequest;
import com.example.VadarodProject.model.JwtAuthentificationResponse;
import com.example.VadarodProject.service.SignService;
import com.example.VadarodProject.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "oauth")
@RequiredArgsConstructor
public class JwtController {
    private final SignService signService;
    private final RefreshTokenService refreshTokenService;

    @RequestMapping(value = "sign-in", method = RequestMethod.POST)
    public JwtAuthentificationResponse signIn(@RequestBody AuthentificationRequest request
    ) {
        return signService.signIn(request);
    }

    @RequestMapping(value = "sign-up", method = RequestMethod.POST)
    public JwtAuthentificationResponse signUp(@RequestBody AuthentificationRequest request
    ) {
        return signService.signUp(request);
    }

    @RequestMapping(value = "refresh",method = RequestMethod.POST)
    public JwtAuthentificationResponse refresh(@RequestParam("refresh_token") String token){
        return refreshTokenService.refresh(token);
    }
}
