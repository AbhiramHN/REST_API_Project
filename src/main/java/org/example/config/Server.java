package org.example.config;

import org.example.resource.StudentResource;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;

import java.net.URI;

public class Server {

    public static void main(String[] args) {

        URI baseUri = URI.create("http://localhost:8080/api/");

        ResourceConfig config = new ResourceConfig();

        config.register(StudentResource.class);

        GrizzlyHttpServerFactory.createHttpServer(baseUri, config);

        System.out.println("JAX-RS server started at http://localhost:8080/api/");
    }
}