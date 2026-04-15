package com.flypass.banking.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Flypass Banking API", version = "1.0", description = "Gestión de clientes, cuentas y transacciones"))
public class OpenApiConfig {
}
