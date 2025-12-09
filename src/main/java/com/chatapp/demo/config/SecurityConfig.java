package com.chatapp.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/", "/register", "/rooms", "/chat",
                                "/auth/**", "/ws/**", "/css/**", "/js/**"
                        ).permitAll()
                        .anyRequest().permitAll()  // allow EVERYTHING
                )
                .formLogin(login -> login.disable()) // disable spring form login
                .httpBasic(basic -> basic.disable()); // disable basic auth popup

        return http.build();
    }
}
