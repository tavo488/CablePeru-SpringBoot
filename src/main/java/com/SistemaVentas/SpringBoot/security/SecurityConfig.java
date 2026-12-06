package com.SistemaVentas.SpringBoot.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

/**
 * Configuración de seguridad de la web.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }
        @Bean
        public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

                CookieCsrfTokenRepository csrfTokenRepository = CookieCsrfTokenRepository.withHttpOnlyFalse();
                CsrfTokenRequestAttributeHandler csrfRequestHandler = new CsrfTokenRequestAttributeHandler();

                http
                                .csrf(csrf -> csrf
                                                .csrfTokenRepository(csrfTokenRepository)
                                                .csrfTokenRequestHandler(csrfRequestHandler))
                                .addFilterAfter(new CsrfCookieFilter(), BasicAuthenticationFilter.class)

                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers(
                                                                "/",
                                                                "/nosotros", "/servicios", "/planes",
                                                                "/cobertura", "/seguimiento", "/contacto",
                                                                "/preguntas-frecuentes",
                                                                "/css/**", "/js/**", "/img/**",
                                                                "/error", "/error/**")
                                                .permitAll()

                                                .requestMatchers("/login", "/registro", "/registro/guardar").permitAll()
                                                .requestMatchers("/admin/planes/**", "/admin/empleados/**",
                                                                "/admin/clientes/**")
                                                .hasRole("ADMINISTRADOR")
                                                .requestMatchers("/admin/solicitudes/**", "/admin/contrataciones/**")
                                                .hasAnyRole("ADMINISTRADOR", "ATENCION_CLIENTE")
                                                .requestMatchers("/admin/instalaciones/programar",
                                                                "/admin/instalaciones/*/eliminar")
                                                .hasRole("ADMINISTRADOR")
                                                .requestMatchers("/admin/instalaciones/**")
                                                .hasAnyRole("ADMINISTRADOR", "TECNICO_CAMPO")
                                                .requestMatchers("/admin", "/admin/**")
                                                .hasAnyRole("ADMINISTRADOR", "ATENCION_CLIENTE", "TECNICO_CAMPO")
                                                .requestMatchers("/cliente", "/cliente/**").hasRole("CLIENTE")
                                                .anyRequest().authenticated())

                                .formLogin(form -> form
                                                .loginPage("/login")
                                                .loginProcessingUrl("/login")
                                                .successHandler(new RolBasedAuthenticationSuccessHandler())
                                                .failureUrl("/login?error")
                                                .permitAll())

                                .logout(logout -> logout
                                                .logoutUrl("/logout")
                                                .logoutSuccessUrl("/login?logout")
                                                .permitAll())

                                .exceptionHandling(ex -> ex
                                                .accessDeniedPage("/error/403"));

                return http.build();
        }
}
