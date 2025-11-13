package com.example.TP6_JAX_RS.config;

import com.example.TP6_JAX_RS.controllers.CategoryRestController;
import com.example.TP6_JAX_RS.controllers.ItemRestController;
import jakarta.ws.rs.ApplicationPath;
import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.context.annotation.Configuration;

@Configuration
@ApplicationPath("/api")
public class MyConfig extends ResourceConfig {
    public MyConfig() {
        register(CategoryRestController.class);
        register(ItemRestController.class);
    }
}
