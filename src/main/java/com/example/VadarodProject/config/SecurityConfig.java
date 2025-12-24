package com.example.VadarodProject.config;

import com.example.VadarodProject.exception.AuthentificationPoint;
import com.example.VadarodProject.exception.CustomAccessDeniedHandler;
import com.example.VadarodProject.security.JwtAuthentificationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthentificationFilter jwtAuthentificationFilter;

    @Bean
    public PasswordEncoder byCriptPasswordEncoder(){
//        return NoOpPasswordEncoder.getInstance();
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception{
        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/cure/find"
                                , "/cure/findAll"
                                , "/recipe/**"
                                , "/user/add"
                                , "/oauth/**"
                        ).permitAll()
                        .requestMatchers("/client/**"
                                , "/client/add"
                        ).authenticated()
                        .requestMatchers("user/find/**").hasAuthority("admin")
                )
                .addFilterBefore(jwtAuthentificationFilter, BasicAuthenticationFilter.class)
                .exceptionHandling(ex->{ex.authenticationEntryPoint(new AuthentificationPoint());
                    ex.accessDeniedHandler(new CustomAccessDeniedHandler());}
                )

        ;
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}
