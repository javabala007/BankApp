package com.bala.bank.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
@EnableWebSecurity
public class securityConfig {

	public SecurityFilterChain SecurityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(auth -> auth.requestMatchers("/api/accounts/**").authenticated()
        		.requestMatchers(HttpMethod.POST,"/api/accounts").permitAll()
        		.anyRequest().permitAll())
        .formLogin(form -> form.permitAll())
        .csrf(csrf -> csrf.disable());
		return http.build();
		
	}
	@Bean
	public UserDetailsService userdetailsservice(PasswordEncoder passwordEncoder) {
		UserDetails user=User.withUsername("bala")
				.password(passwordEncoder.encode("Bala@123"))
				.roles("ADMIN").build();
		
		UserDetails user2=User.withUsername("raja")
				.password(passwordEncoder.encode("Raja@123"))
				.roles("USER").build();
		return new InMemoryUserDetailsManager(user,user2);
		
	}
	@Bean
 public  PasswordEncoder passwordEncoder() {
	   
	   return new BCryptPasswordEncoder();
   }
	
}
