package com.startupincubator.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI startupIncubatorAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AI Startup Incubator API")
                        .version("1.0")
                        .description("REST API for AI Startup Incubator"));
    }

}