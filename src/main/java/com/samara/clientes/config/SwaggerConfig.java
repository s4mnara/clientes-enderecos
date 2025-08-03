package com.samara.clientes.config;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Clientes e Endereços")
                        .version("v1")
                        .description("API para cadastro de clientes com endereço automático via CEP usando ViaCEP e Factory Method"));
    }
}
