package com.javaexpress.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfiguration {


    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()

               
                .info(new Info()
                        .title("Finance Data Processing and Access Control Backend APIs.")
                        .version("1.0")
                        .description("API for managing financial records, users, and dashboard insights"));

               
               

               
    }
}
