package com.example.Student_LMS_one.Security;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class Config {
	
	@Autowired
	private UserDetailsService userdetails;
	
	
	@SuppressWarnings("deprecation")
	@Bean
	public DaoAuthenticationProvider authProvider() {
		
		DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
		provider.setUserDetailsService(userdetails);
		provider.setPasswordEncoder(passwordEncoder());
		
		return provider;	
		
	}

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            
            .authenticationProvider(authProvider())
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))

            
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))

           
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/Api/GetAllStudent").hasAnyRole("ADMIN", "TEACHER", "STUDENT")
                .requestMatchers("/Api/DeletStudentByid").hasRole("ADMIN")
                .requestMatchers("/Api/CreateStudent").hasRole("ADMIN")
                .requestMatchers("/Api/UpdateStudent").hasAnyRole("ADMIN", "TEACHER")
                .requestMatchers("/Api/CreateUser").permitAll()
                .requestMatchers("/Api/GetUser/**").permitAll()
               
                
                .anyRequest().authenticated()
            )
            
           

           
            		
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList(
            "http://localhost:5173",
            "http://localhost:8080"
        ));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("*"));
        configuration.setAllowCredentials(true);
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
    	
        return new BCryptPasswordEncoder();
    }
}
