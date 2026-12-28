package ma.fst.studentapi.config;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.*;
@Configuration
public class OpenApiConfig {
    @Bean public OpenAPI studentAPI(){
        return new OpenAPI().info(new Info().title("Student API — TP 8").version("1.0")
           .description("Spring Boot · JPA · DTO Record · Mapper · API REST"));
    }
}
