package com.example.MultipleUsers.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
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
public class HomeConfig {
	
	@Bean
	PasswordEncoder getencoder() {
		return new BCryptPasswordEncoder(12);
	}
	
	@Bean
	public UserDetailsService getUserDetailsService(PasswordEncoder en) {
		
		UserDetails u1=User.withUsername("Raghu")
				.password(en.encode("12345"))
				.roles("STUDENT")
				.build();
		
		UserDetails u2=User.withUsername("Ram")
				.password(en.encode("12345"))
				.roles("STUDENT","PM")
				.build();
		UserDetails u3=User.withUsername("Raja")
				.password(en.encode("12345"))
				.roles("STUDENT","ADMIN","PM")
				.build();
		
		
		return   new InMemoryUserDetailsManager(u1,u2,u3);
		
	}
	
	@Bean
	public SecurityFilterChain chain(HttpSecurity hs) {
		
		return hs
				.csrf(t->t.disable())
				.authorizeHttpRequests(
						auth->auth.requestMatchers("/public/**")
						.permitAll()
						.requestMatchers("/view").hasRole("STUDENT")
						.requestMatchers("/uploads").hasAnyRole("PM")
						.requestMatchers("/settings").hasAnyRole("ADMIN","PM","STUDENT")
						.anyRequest().authenticated()
						
						).formLogin(Customizer.withDefaults())
				.httpBasic(Customizer.withDefaults())
				.build();
				
		
	}

}
