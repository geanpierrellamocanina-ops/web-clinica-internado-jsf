package com.clinica.internado.api.rest;

import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;
import jakarta.ws.rs.ApplicationPath;

@ApplicationPath("/api")
public class RestFulConfig extends ResourceConfig {

    public RestFulConfig() {
        register(PacienteResource.class);
        register(JacksonFeature.class);
    }
}
