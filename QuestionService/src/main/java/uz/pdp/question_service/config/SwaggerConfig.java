package uz.pdp.question_service.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "QUESTION SERVICE",
                version = "2.6.0",
                description = "QUESTION SERVICE Documentation"),
        servers = @Server(url = "http://localhost:5510", description = "Local Server")
)
public class SwaggerConfig {

}