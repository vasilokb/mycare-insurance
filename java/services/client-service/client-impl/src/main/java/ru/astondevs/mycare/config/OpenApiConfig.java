package ru.astondevs.mycare.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
	
	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
			.components(new Components()
				.addSecuritySchemes("keycloakIdHeader", new SecurityScheme()
					.name("X-Keycloak-Id")
					.type(SecurityScheme.Type.APIKEY)
					.in(SecurityScheme.In.HEADER))
				.addSecuritySchemes("userIdHeader", new SecurityScheme()
					.name("X-User-Id")
					.type(SecurityScheme.Type.APIKEY)
					.in(SecurityScheme.In.HEADER))
				.addSecuritySchemes("rolesHeader", new SecurityScheme()
					.name("X-User-Roles")
					.description("Обязательно нужно добавить ROLE_ перед именем роли!!!")
					.type(SecurityScheme.Type.APIKEY)
					.in(SecurityScheme.In.HEADER))
			)
			.addSecurityItem(new SecurityRequirement()
				.addList("userIdHeader")
				.addList("keycloakIdHeader")
				.addList("rolesHeader"));
	}
}

