package com.example.demo.security;
import org.springframework.http.HttpMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            

            .authorizeHttpRequests(auth -> auth

            	    // Public APIs
            		.requestMatchers("/api/auth/**").permitAll()
            		.requestMatchers("/api/email/test").permitAll()
            	    // Public Registration API
            	    .requestMatchers(HttpMethod.POST, "/api/users").permitAll()

            	    // ADMIN only
            	    .requestMatchers("/api/users/**").hasRole("ADMIN")
            	    .requestMatchers("/api/dashboard/**").hasRole("ADMIN")

            	    // ADMIN and HR
            	    .requestMatchers("/api/candidates/**")
            	    .hasAnyRole("ADMIN", "HR")
            	    
            	 // Resume APIs
            	    .requestMatchers("/api/resume/**")
            	    .hasAnyRole("ADMIN", "HR")

            	    // ADMIN, HR and INTERVIEWER
            	    .requestMatchers("/api/interviews/**")
            	    .hasAnyRole("ADMIN", "HR", "INTERVIEWER")
            	    
            	 // Result APIs
            	    .requestMatchers("/api/results/**")
            	    .hasAnyRole("ADMIN", "HR")
            	    
            	    // All other APIs require authentication
            	    .anyRequest().authenticated()
            	)

            .httpBasic(Customizer.withDefaults());

        http.addFilterBefore(jwtFilter,
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration configuration)
            throws Exception {

        return configuration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}