package org.jdbctemplate.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI (Swagger) configuration for the Banking service.
 *
 * - Adds a custom OpenAPI Info section (title, version, description).
 * - Registers a default Server entry that points to the local dev server.
 * - (Optional) Configures a Bearer JWT security scheme and a global requirement.
 *
 * After adding the dependency in pom.xml, include this config in the project.
 */
@Configuration
public class OpenApiConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Banking API")
                        .version("0.0.1")
                        .description("REST API Banking System Web Service API JDBC Template")
                        .contact(new Contact().name("Milad Rostami").email("miladrostami24@gamil.com"))
                )
// server for local development — set it to the actual URL of the service in prod
                .addServersItem(new Server().url("http://localhost:9900").description("Local server"))
// Optional: if you want JWT bearer security applied globally uncomment the lines below
//.components(new Components()
// .addSecuritySchemes(SECURITY_SCHEME_NAME,
// new SecurityScheme()
// .name("Authorization")
// .type(SecurityScheme.Type.HTTP)
// .scheme("bearer")
// .bearerFormat("JWT")))
//.addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                ;
    }
}