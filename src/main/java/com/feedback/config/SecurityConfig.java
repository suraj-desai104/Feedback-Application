package com.feedback.config;

import org.springframework.context.annotation.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Collections;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	    http
	        .csrf().disable()
	        .authorizeHttpRequests(auth -> auth
	            // public URLs
	            .requestMatchers("/", "/verify", "/signup", "/register", "/css/**", "/js/**").permitAll()

	            // ADMIN role URLs (put first)
	            .requestMatchers("/feedlist","/update/**","/view/**", "/delete/**").hasAnyRole("ADMIN","USER")
	            .requestMatchers(  "/view/**").hasRole("ADMIN")

	            // USER role URLs
	            .requestMatchers("/addfeed", "/sendFeed").hasRole("USER")

	            // Any other requests require authentication
	            .anyRequest().authenticated()
	        )
	        .formLogin().disable()
	        .logout().disable()
	        .addFilterBefore(new OncePerRequestFilter() {
	            @Override
	            protected void doFilterInternal(HttpServletRequest request,
	                                            HttpServletResponse response,
	                                            FilterChain filterChain)
	                    throws IOException, jakarta.servlet.ServletException {

	                Object userid = request.getSession().getAttribute("userid");

	                if (userid != null) {
	                    if ((int) userid == 0) {
	                        SecurityContextHolder.getContext().setAuthentication(
	                                new UsernamePasswordAuthenticationToken(
	                                        "admin",
	                                        null,
	                                        Collections.singletonList(
	                                                new SimpleGrantedAuthority("ROLE_ADMIN"))
	                                )
	                        );
	                    } else {
	                        SecurityContextHolder.getContext().setAuthentication(
	                                new UsernamePasswordAuthenticationToken(
	                                        "user",
	                                        null,
	                                        Collections.singletonList(
	                                                new SimpleGrantedAuthority("ROLE_USER"))
	                                )
	                        );
	                    }
	                }

	                filterChain.doFilter(request, response);
	            }
	        }, org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class);

	    return http.build();
	}

}
