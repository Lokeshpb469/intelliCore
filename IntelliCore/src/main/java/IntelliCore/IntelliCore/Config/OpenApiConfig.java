package IntelliCore.IntelliCore.Config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI intellicoreOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Intellicore User Management API")
                        .description("Spring Boot backend project for user management with CRUD, validation, DTO, mapper, JPA, search, pagination, and sorting")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Lokesh")
                                .email("your-email@example.com"))
                        .license(new License()
                                .name("Apache 2.0")))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation"));
    }
}