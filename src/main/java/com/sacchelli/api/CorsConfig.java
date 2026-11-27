package com.sacchelli.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Libera o front-end para chamar a API.
 * Em produção, defina CORS_ORIGINS com a URL do seu front (ex.: https://meu-app.vercel.app)
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${cors.origins}")
    private String[] origins;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(origins)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS");
    }
}
