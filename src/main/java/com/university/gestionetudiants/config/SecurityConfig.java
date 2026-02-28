package com.university.gestionetudiants.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .csrf(csrf -> csrf
                                                .ignoringRequestMatchers(new AntPathRequestMatcher("/h2-console/**")))
                                .authorizeHttpRequests(authz -> authz
                                                .requestMatchers("/css/**", "/webjars/**", "/h2-console/**").permitAll()
                                                .requestMatchers("/login").permitAll()
                                                .anyRequest().authenticated())
                                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin())) // Nécessaire
                                                                                                       // pour la
                                                                                                       // console H2
                                .formLogin(form -> form
                                                .loginPage("/login")
                                                .defaultSuccessUrl("/dashboard", true)
                                                .permitAll())
                                .logout(logout -> logout
                                                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                                                .logoutSuccessUrl("/login?logout")
                                                .invalidateHttpSession(true)
                                                .deleteCookies("JSESSIONID")
                                                .permitAll())
                                .sessionManagement(session -> session
                                                .maximumSessions(1)
                                                .expiredUrl("/login?expired"));

                return http.build();
        }

        @Bean
        public UserDetailsService userDetailsService() {
                // Pour un projet d'exportation simple, nous gardons la configuration en mémoire
                UserDetails admin = User.withUsername("admin")
                                .password("{noop}admin123") // {noop} signifie pas d'encodage (pour démo)
                                .roles("ADMIN")
                                .build();

                UserDetails user = User.withUsername("user")
                                .password("{noop}user123")
                                .roles("USER")
                                .build();

                return new InMemoryUserDetailsManager(admin, user);
        }
}
