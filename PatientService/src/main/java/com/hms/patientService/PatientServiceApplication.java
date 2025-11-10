package com.hms.patientService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.filter.CommonsRequestLoggingFilter;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/**
 * Main entrypoint1 for the Patient Service Spring Boot application.
 */
@SpringBootApplication
public class PatientServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientServiceApplication.class, args);
    }

    /**
     * Simple OpenAPI (springdoc) bean to set API title/version for Swagger UI.
     * Requires the springdoc-openapi-starter-webmvc-ui dependency in pom.xml.
     */
    @Bean
    public OpenAPI patientServiceOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("HMS Patient Service API")
                .version("v1")
                .description("Patient CRUD and search API for the Hospital Management System"));
    }

    /**
     * Optional: a request logging filter useful for development.
     * It logs basic request info (URI, query string, client addr) but does NOT log request body.
     * We will mask PII manually in controllers or a dedicated filter later.
     */
    @Bean
    public CommonsRequestLoggingFilter requestLoggingFilter() {
        CommonsRequestLoggingFilter f = new CommonsRequestLoggingFilter();
        f.setIncludeClientInfo(true);
        f.setIncludeQueryString(true);
        f.setIncludePayload(false);
        f.setMaxPayloadLength(1000);
        return f;
    }
}

