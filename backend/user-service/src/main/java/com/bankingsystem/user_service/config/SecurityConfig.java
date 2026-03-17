package com.bankingsystem.user_service.config;

import com.bankingsystem.user_service.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // allow actuator
                        .requestMatchers("/actuator/**").permitAll()

                        // public login
                        .requestMatchers("/auth/**").permitAll()

                        // ADMIN APIs
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // MANAGER APIs
                        .requestMatchers("/manager/**")
                        .hasAnyRole("ADMIN","MANAGER")

                        // EMPLOYEE APIs
                        .requestMatchers("/employee/**")
                        .hasAnyRole("ADMIN","EMPLOYEE")

                        // CUSTOMER APIs
                        .requestMatchers("/customer/**")
                        .hasRole("CUSTOMER")

                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

}
//
//package com.bankingsystem.user_service.config;
//
//import com.bankingsystem.user_service.security.JwtAuthenticationFilter;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//public class SecurityConfig {
//
//    private final JwtAuthenticationFilter jwtAuthenticationFilter;
//
//    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
//        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
//    }
//
//    @Bean
//    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//
//        http
//                .csrf(csrf -> csrf.disable())
//
//                .sessionManagement(session ->
//                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//
//                .authorizeHttpRequests(auth -> auth
//
//                        // Public endpoints
//                        .requestMatchers("/auth/**").permitAll()
//                        .requestMatchers("/actuator/**").permitAll()
//
//                        // Role based endpoints
//                        .requestMatchers("/admin/**").hasRole("ADMIN")
//
//                        .requestMatchers("/manager/**")
//                        .hasAnyRole("ADMIN","MANAGER")
//
//                        .requestMatchers("/employee/**")
//                        .hasAnyRole("ADMIN","EMPLOYEE")
//
//                        .requestMatchers("/customer/**")
//                        .hasRole("CUSTOMER")
//
//                        .anyRequest().authenticated()
//                )
//
//                // Add JWT filter
//                .addFilterBefore(jwtAuthenticationFilter,
//                        UsernamePasswordAuthenticationFilter.class);
//
//        return http.build();
//    }
//}