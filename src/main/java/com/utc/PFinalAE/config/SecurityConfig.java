package com.utc.PFinalAE.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests((requests) -> requests
                .requestMatchers("/login", "/css/**").permitAll() // Público
                .anyRequest().authenticated() // Todo lo demás pide login
            )
            .formLogin((form) -> form
                .loginPage("/login") // Nuestra vista personalizada
                .defaultSuccessUrl("/cargos", true) // A dónde ir al entrar
                .permitAll()
            )
            .logout((logout) -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // Usuario: admin | Contraseña: tu_cedula (ej: 12345)
        // Usamos {noop} para que no pida encriptación compleja por ahora
        UserDetails user = User.withUsername("admin")
            .password("{noop}12345") 
            .roles("USER")
            .build();
        
        UserDetails usuario2 = User.withUsername("Jonathan_Alay")
                .password("{noop}1725942732") // Cédula de Juan
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(user, usuario2);
    }
}