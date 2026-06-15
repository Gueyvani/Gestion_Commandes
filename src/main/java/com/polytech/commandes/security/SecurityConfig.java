package com.polytech.commandes.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.
        UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;
    private final AuthenticationProvider authenticationProvider;

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                /*.authorizeHttpRequests(auth ->
                        auth

                                .requestMatchers(
                                        "/api/auth/**",
                                        //"/api/utilisateurs/**",
                                        "/swagger-ui/**",
                                        "/swagger-ui.html",
                                        "/api-docs/**")
                                .permitAll()

                                .requestMatchers("/api/utilisateurs/**")
                                .hasRole("ADMIN")

                                .requestMatchers("/api/roles/**")
                                .hasRole("ADMIN")

                                .requestMatchers("/api/commandes/**")
                                .hasAnyRole("ADMIN","USER")

                                .requestMatchers("/api/produits/**")
                                .hasAnyRole("ADMIN","USER")

                                .anyRequest()
                                .authenticated()

                                .anyRequest()
                                .authenticated())

                .authenticationProvider(
                        authenticationProvider)

                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);*/

                //Autoriser temporairement tous mes endpoints

                .authorizeHttpRequests(auth ->
                        auth
                                .anyRequest()
                                .permitAll());

        return http.build();


    }
}