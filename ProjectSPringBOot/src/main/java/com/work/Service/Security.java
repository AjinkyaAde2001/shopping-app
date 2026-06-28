package com.work.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class Security {
@Autowired
private PasswordEncoder passwordEncoder;
	 @Bean
	    public UserDetailsService userDetailsService() {
	        return new CustomerUserDetailService() ;
	    }
	 @Bean
	    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	        return config.getAuthenticationManager();
	    }
	 
	 @Bean
	    public DaoAuthenticationProvider daoAuthenticationProvider() {
	        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
	        authProvider.setUserDetailsService(userDetailsService());
	        authProvider.setPasswordEncoder(passwordEncoder); // comes from AppConfig
	        return authProvider;
	    }
	 @Bean
	 public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		 
		 http
		 
		 .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/admin/**").hasRole("ADMIN")
	                .requestMatchers("/", "/register1","/register", "/login", "/shop/**", "/productImages/**", "/css/**", "/js/**", "/images/**").permitAll()
	                .requestMatchers("/cart/**").authenticated() // 🔒 Now cart is protected
	                .anyRequest().authenticated()
	            )
	            .formLogin(login -> login
	                .loginPage("/login")
	                .successHandler((request, response, authentication) -> { // ✅ Role-based redirection
	                    authentication.getAuthorities().forEach(auth -> {
	                        try {
	                            if (auth.getAuthority().equals("ROLE_ADMIN")) {
	                                response.sendRedirect("/admin");
	                            } else {
	                            	System.out.println("=======================not found=======================");
	                            System.out.println(auth.getAuthority());
	                                response.sendRedirect("/");
	                            }
	                        } catch (Exception e) {
	                            throw new RuntimeException(e);
	                        }
	                    });
	                })
	                .permitAll()
	            )
	            .logout(logout -> logout
	                .logoutUrl("/logout")
	                .logoutSuccessUrl("/login?logout")
	                .permitAll()
	                )
	            .authenticationProvider(daoAuthenticationProvider());  
		return http.build();
		 
		 
	 }
}
