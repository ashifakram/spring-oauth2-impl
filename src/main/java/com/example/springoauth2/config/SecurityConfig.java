package com.example.springoauth2.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import com.example.springoauth2.controller.DemoController;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	private static final Logger log = LoggerFactory.getLogger(SecurityConfig.class);

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        
        http
            .authorizeHttpRequests(authorize -> authorize
                // Allow anyone to access the public API and the root path
                .requestMatchers("/", "/api/public/*").permitAll()
                // All other requests must be authenticated
                .anyRequest().authenticated() 
            )
            .oauth2Login(oauth2 -> oauth2
                // Enable OAuth2 login and use all default configurations
                // This line automatically registers the OAUTH2 Login Authentication Filter
                .defaultSuccessUrl("/api/private", true)
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/") // Redirect to the public home page on logout
            )
            // Disabling CSRF for simplicity in a REST-only setup,
            .csrf(csrf -> csrf.disable());
        
        log.warn("This is warn log from SecurityConfig ");
        log.error("This is another error log from SecurityConfig");
       


        return http.build();
    }
}
