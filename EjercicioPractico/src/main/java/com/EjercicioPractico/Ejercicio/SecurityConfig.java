package com.EjercicioPractico.Ejercicio;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

/**
 *
 * @author abbyc
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/login", "/webjars/**", "/css/**", "/js/**").permitAll()
                .requestMatchers("/usuarios/**", "/roles/**")
                .hasRole("ADMIN")
                .requestMatchers("/eventos/crear", "/eventos/editar/**", "/eventos/eliminar/**")
                .hasAnyRole("ADMIN", "ORGANIZADOR")
                .requestMatchers("/eventos/**")
                .hasAnyRole("ADMIN", "ORGANIZADOR", "CLIENTE")
                .anyRequest().authenticated()
        );

        http.formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .successHandler(successHandler())
                .failureUrl("/login?error=true")
                .permitAll()
        );

        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
        );

        http.exceptionHandling(ex -> ex
                .accessDeniedPage("/acceso_denegado")
        );

        return http.build();
    }

    @Bean
    public AuthenticationSuccessHandler successHandler() {
        return (request, response, authentication) -> {

            var authorities = authentication.getAuthorities();

            for (var auth : authorities) {

                String rol = auth.getAuthority();

                if (rol.equals("ROLE_ADMIN")) {
                    response.sendRedirect("/");
                    return;
                }

                if (rol.equals("ROLE_ORGANIZADOR")) {
                    response.sendRedirect("/eventos");
                    return;
                }

                if (rol.equals("ROLE_CLIENTE")) {
                    response.sendRedirect("/eventos");
                    return;
                }
            }

            response.sendRedirect("/");
        };
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
