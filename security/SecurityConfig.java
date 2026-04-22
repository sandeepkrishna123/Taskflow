package com.example.Taskflow.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	@Autowired
	JwtFilter jwtFilter;
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		http
        .csrf(csrf -> csrf.disable())  // disable CSRF for API

        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/api/auth/**").permitAll()
             .requestMatchers("/api/admin/**").hasRole("ADMIN")
             .requestMatchers("/api/tasks/**").hasAnyRole("user","ADMIN")
            .anyRequest().authenticated()                  // 🔒 protect others
        )
        .addFilterBefore(jwtFilter, 
                org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class
            )
        .formLogin(form -> form.disable())   // disable default login form
        .httpBasic(basic -> basic.disable());

    return http.build();
		
	}

}
