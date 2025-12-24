package com.example.VadarodProject.security;

import com.example.VadarodProject.model.AuthentificationRequest;
import com.example.VadarodProject.model.JwtAuthentificationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "oauth")
@RequiredArgsConstructor
public class JwtController {
    private final SignService signService;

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
}
