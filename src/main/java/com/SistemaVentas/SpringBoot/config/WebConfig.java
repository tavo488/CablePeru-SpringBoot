package com.SistemaVentas.SpringBoot.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Mapea rutas "limpias" hacia las vistas Thymeleaf correspondientes  para que se
 * puedan usar como "/", "/login", "/registro" y "/admin" tanto en
 * los enlaces del sitio como en la configuración de Spring Security */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/login").setViewName("login");
        registry.addViewController("/registro").setViewName("registro");
        registry.addViewController("/error/403").setViewName("error/403");
    }
}
