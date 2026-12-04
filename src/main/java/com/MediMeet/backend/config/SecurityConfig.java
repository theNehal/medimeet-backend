package com.MediMeet.backend.config;

import com.MediMeet.backend.security.CustomUserDetailsService;
import com.MediMeet.backend.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;
    private final CustomUserDetailsService userDetailsService;

    public SecurityConfig(JwtAuthenticationFilter jwtFilter,
                          CustomUserDetailsService userDetailsService) {
        this.jwtFilter = jwtFilter;
        this.userDetailsService = userDetailsService;
    }
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()   // Public routes
                        //.requestMatchers(org.springframework.http.HttpMethod.POST, "/api/patients").permitAll() // Sign Up
                        .requestMatchers(HttpMethod.POST, "/api/patients").permitAll()

                        .requestMatchers(HttpMethod.GET, "/api/patients")
                        .hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/api/patients/*")
                        .hasAnyRole("ADMIN", "PATIENT")

                        .requestMatchers(HttpMethod.PUT, "/api/patients/*")
                        .hasAnyRole("ADMIN", "PATIENT")

                        .requestMatchers(HttpMethod.DELETE, "/api/patients/*")
                        .hasAnyRole("ADMIN", "PATIENT")
                        .requestMatchers(org.springframework.http.HttpMethod.POST, "/api/doctors").hasRole("ADMIN")
                        .requestMatchers("/api/admins/**").hasRole("ADMIN") // Admin only

                        .requestMatchers(HttpMethod.POST, "/api/doctors").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/doctors/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/doctors/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/doctors/**")
                        .hasAnyRole("ADMIN", "DOCTOR", "PATIENT")
                        .requestMatchers("/api/patients/**").hasAnyRole("ADMIN", "PATIENT", "DOCTOR") // Doctors and Admins need to see patients
                        .requestMatchers(
                                org.springframework.http.HttpMethod.GET,
                                "/api/appointments/doctor"
                        ).hasAnyRole("ADMIN", "DOCTOR")

                        .requestMatchers(org.springframework.http.HttpMethod.GET, "/api/appointments/my")
                        .hasAnyRole("ADMIN", "PATIENT")

                        .requestMatchers(org.springframework.http.HttpMethod.GET, "/api/appointments")
                        .hasRole("ADMIN")

                        .requestMatchers("/api/appointments/**").hasAnyRole("ADMIN", "PATIENT", "DOCTOR") // Everyone deals with appointments
                        .anyRequest().authenticated()              // Secured routes
                )
                .userDetailsService(userDetailsService)
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public org.springframework.web.cors.CorsConfigurationSource corsConfigurationSource() {
        org.springframework.web.cors.CorsConfiguration configuration = new org.springframework.web.cors.CorsConfiguration();
        configuration.setAllowedOriginPatterns(java.util.List.of("https://lovable.dev", "https://*.lovable.dev", "https://*.lovable.app","https://medimeet-ui.onrender.com", "*"));
        configuration.setAllowedMethods(java.util.List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(java.util.List.of("*"));
        configuration.setAllowCredentials(true);
        org.springframework.web.cors.UrlBasedCorsConfigurationSource source = new org.springframework.web.cors.UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public AuthenticationManager authManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
