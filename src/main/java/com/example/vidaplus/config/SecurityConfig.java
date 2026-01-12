package com.example.vidaplus.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    private final CorsConfigurationSource corsConfigurationSource;

    public SecurityConfig(CorsConfigurationSource corsConfigurationSource) {
        this.corsConfigurationSource = corsConfigurationSource;
    }

    @Bean
    public SecurityContextRepository securityContextRepository() {
        return new HttpSessionSecurityContextRepository();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource))
            .csrf(csrf -> csrf.disable())
            .securityContext(context -> context
                .securityContextRepository(securityContextRepository())
            )
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED) // Permite sessões HTTP
            )
            .authorizeHttpRequests(auth -> auth
                // Endpoints públicos
                .requestMatchers("/api/auth/register", "/api/auth/login", "/api/test/auth").permitAll()
                // Endpoints protegidos por role
                .requestMatchers("/api/pacientes/**").hasAnyRole("PACIENTE", "PROFISSIONAL", "ADMIN")
                .requestMatchers("/api/profissionais/**").hasAnyRole("PROFISSIONAL","PACIENTE", "ADMIN")
                .requestMatchers("/api/consultas/**").hasAnyRole("PACIENTE", "PROFISSIONAL", "ADMIN")
                .requestMatchers("/api/exames/**").hasAnyRole("PROFISSIONAL", "ADMIN")
                .requestMatchers("/api/prontuarios/**").hasAnyRole("PACIENTE", "PROFISSIONAL", "ADMIN")
                .requestMatchers("/api/telemedicina/**").hasAnyRole("PACIENTE", "PROFISSIONAL", "ADMIN")
                .requestMatchers("/api/auth/**").permitAll()
                // Qualquer outra requisição requer autenticação
                .anyRequest().authenticated()
            )
            .formLogin(form -> form.disable()) // Desabilita formulário de login padrão
            .httpBasic(httpBasic -> httpBasic.disable()); // Desabilita basic auth

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        // Spring Security 7.0 detecta automaticamente o UserDetailsService (@Service)
        // e o PasswordEncoder (@Bean) e os configura automaticamente
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
