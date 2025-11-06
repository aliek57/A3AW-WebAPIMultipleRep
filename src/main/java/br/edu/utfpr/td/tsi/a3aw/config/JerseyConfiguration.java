package br.edu.utfpr.td.tsi.a3aw.config;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.stereotype.Component;

import br.edu.utfpr.td.tsi.a3aw.endpoint.UsuarioEndpoint;
import br.edu.utfpr.td.tsi.a3aw.endpoint.UsuarioTextWriter;
import br.edu.utfpr.td.tsi.a3aw.endpoint.UsuarioXmlWriter;

import jakarta.ws.rs.ApplicationPath;

@Component
@ApplicationPath("/a3aw-api")
public class JerseyConfiguration extends ResourceConfig {

    public JerseyConfiguration() {
        this.register(UsuarioEndpoint.class);        
        this.register(UsuarioTextWriter.class);
        this.register(UsuarioXmlWriter.class);
    }
}