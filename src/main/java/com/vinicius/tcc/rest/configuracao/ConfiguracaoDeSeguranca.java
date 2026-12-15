/*
package com.vinicius.tcc.rest.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ConfiguracaoDeSeguranca{
	
	//@Bean
	//protected SecurityFilterChain filterChain (HttpSecurity httpSecurity) throws Exception {
		//httpSecurity.csrf(csrf -> csrf.disable());
		//httpSecurity.csrf(AbstractHttpConfigurer::disable);
		//return httpSecurity.build();
	//}
	
	//@Bean
	//public AuthenticationManager authenticationManagerBean() throws Exception {
	  // return new AuthenticationManage;
	//}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
		return httpSecurity
				.csrf(csrf -> csrf.disable())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.authorizeHttpRequests(authorize -> authorize
						//.requestMatchers(HttpMethod.GET, "/usuarios").hasRole("USUARIO"))
						.requestMatchers(HttpMethod.GET, "/usuarios/1").permitAll()
						//.requestMatchers(HttpMethod.GET, "/usuarios").hasRole("USUARIO"))
						.requestMatchers(HttpMethod.GET, "/usuarios/3").permitAll()
						.requestMatchers(HttpMethod.POST, "/autenticacao/login").permitAll()
						.requestMatchers(HttpMethod.POST, "/autenticacao/registrar").permitAll()
						.anyRequest().authenticated()
				)
				.build();
	}

    //@Bean
    //AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
	//	return authenticationConfiguration.getAuthenticationManager();
	//}
    
    //@Bean
    //PasswordEncoder passwordEncoder() {
	//	return new BCryptPasswordEncoder();
	//}
	
}
*/