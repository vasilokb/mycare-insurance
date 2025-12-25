package ru.astondevs.mycare.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import ru.astondevs.mycare.security.filter.HeaderAuthenticationFilterMvc;

/**
 * Конфигурация Spring Security для MVC и REST.
 * <p>
 * Подключает {@link HeaderAuthenticationFilterMvc} и задаёт правила доступа к эндпоинтам.
 */
@Configuration
@EnableMethodSecurity
public class SecurityAutoConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v1/user-service/registration/**").permitAll()
                .requestMatchers("/api/v1/user-service/auth/**").permitAll()
                .requestMatchers("/api/v1/client-service/registration/**").permitAll()
                .requestMatchers("/api/v1/client-service/auth/**").permitAll()
                .requestMatchers("/api/v1/employee-service/registration/**").permitAll()
                .requestMatchers("/api/v1/employee-service/auth/**").permitAll()

                .requestMatchers("/swagger-ui.html").permitAll()
                .requestMatchers("/swagger-ui/**").permitAll()
                .requestMatchers("/v3/api-docs/**").permitAll()
                .requestMatchers("/swagger-resources/**").permitAll()
                .requestMatchers("/webjars/**").permitAll()

                .requestMatchers("/actuator/**").permitAll()

                .anyRequest().authenticated()
            )
            .addFilterBefore(new HeaderAuthenticationFilterMvc(),
                UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
