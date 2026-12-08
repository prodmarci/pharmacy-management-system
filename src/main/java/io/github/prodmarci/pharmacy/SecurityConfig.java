package io.github.prodmarci.pharmacy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Permit public access to main routes, H2 console, and static assets
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/medicines/**", "/error", "/h2-console/**", "/css/**", "/js/**").permitAll()
                        .anyRequest().permitAll()
                )
                // 2. Disable CSRF check for H2 Console requests
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/h2-console/**")
                )
                // 3. Allow H2 Console to render inside browser frames
                .headers(headers -> headers
                        .frameOptions(frame -> frame.sameOrigin())
                );

        return http.build();
    }
}