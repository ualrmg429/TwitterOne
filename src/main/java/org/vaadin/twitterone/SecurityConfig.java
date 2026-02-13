package org.vaadin.twitterone;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.context.annotation.Bean;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	    http
	      .authorizeRequests(auth -> auth
	        .requestMatchers(
	          new AntPathRequestMatcher("/"), // tu página principal
	          new AntPathRequestMatcher("/login"),
	          new AntPathRequestMatcher("/oauth2/**"), // necesario para iniciar login
	          new AntPathRequestMatcher("/VAADIN/**"), // recursos Vaadin
	          new AntPathRequestMatcher("/images/**")
	        ).permitAll()
	        .anyRequest().permitAll() // no protegemos ninguna otra vista por ahora
	      )
	      .oauth2Login(oauth2 -> oauth2
	          .defaultSuccessUrl("/usuarioregistrado", true) // tras login, vuelve al inicio
	      )
	      .logout(logout -> logout
	          .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
	          .logoutSuccessUrl("/")
	          .permitAll()
	      )
	      .csrf(csrf -> csrf.disable());

	    return http.build();
	}

}

