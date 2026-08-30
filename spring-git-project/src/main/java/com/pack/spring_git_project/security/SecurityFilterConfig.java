package com.pack.spring_git_project.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityFilterConfig {

	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

	        http.csrf(
	                csrf
	                -> csrf.disable()) // Disable CSRF for APIs
	            .authorizeHttpRequests(
	                auth
	                -> auth.requestMatchers("/get").permitAll()
	                .requestMatchers("/register").permitAll() 
	                .requestMatchers("/login").permitAll()
	                       .anyRequest().authenticated())
	            		   //.httpBasic(Customizer.withDefaults()); // Enable Basic Authentication
	            			.sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
	        return http.build();
	    }
	 
	 //for authentication it will look for AuthenticationManager
	 @Bean
	 public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
		 //by default call DaoAuthentication Provider
		 return authenticationConfiguration.getAuthenticationManager();
		 // look for UserDetailsService -> loadByUserByUserNmae -> return UserDetails
		 
		 //Once the verification is successful, Spring Security automatically writes that 
		 //user's login session details directly into the SecurityContextHolder.
	 }
	 
	 
	 @Bean
	 public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder(); // Strong hashing
	    }
	 
	 
	 
 
	 
	 //If we can to provide our own Dao authentication provide instead of default
	 /*
	    @Bean
	    public DaoAuthenticationProvider authenticationProvider(UserDetailsService userDetailsService,
	        PasswordEncoder passwordEncoder){

	        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
	        provider.setPasswordEncoder(passwordEncoder);
	        return provider;
	    }
	    
	    @Bean
	    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
	        return new InMemoryUserDetailsManager(
	            org.springframework.security.core.userdetails.User.withUsername("john")
	                .password(encoder.encode("password"))
	                .roles("USER")
	                .build(),
	            org.springframework.security.core.userdetails.User.withUsername("admin")
	                .password(encoder.encode("admin123"))
	                .roles("ADMIN")
	                .build()
	        );
	    }
	    */
}
