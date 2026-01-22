package com.sandaruHW.configuration;

import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Arrays;
import java.util.Collections;

@Configuration
public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(
                        HttpSecurity http, CorsConfigurationSource corsConfigurationSource) throws Exception {

                return http
                                .sessionManagement(management -> management
                                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                                .authorizeHttpRequests(Authorize -> Authorize.requestMatchers("/api/**").authenticated()
                                                .requestMatchers("/api/super-admin/**")
                                                .hasRole("ADMIN")
                                                .anyRequest().permitAll())
                                .addFilterBefore(new JwtValidator(),
                                                BasicAuthenticationFilter.class)
                                .csrf(AbstractHttpConfigurer::disable)
                                .cors(
                                                cors -> cors.configurationSource(corsConfigurationSource()))
                                .build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        private CorsConfigurationSource corsConfigurationSource() {
                return new CorsConfigurationSource() {
                        @Override
                        public @Nullable CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
                                CorsConfiguration corsConfiguration = new CorsConfiguration();
                                corsConfiguration.setAllowedOrigins(
                                                Arrays.asList(
                                                                "http://localhost:5173",
                                                                "http://localhost:3000"));
                                corsConfiguration.setAllowedMethods(Collections.singletonList("*"));
                                corsConfiguration.setAllowCredentials(true);
                                corsConfiguration.setAllowedHeaders(Collections.singletonList("*"));
                                corsConfiguration.setExposedHeaders(Arrays.asList("Authorization"));
                                corsConfiguration.setMaxAge(3600L);
                                return corsConfiguration;
                        }
                };
        }
}