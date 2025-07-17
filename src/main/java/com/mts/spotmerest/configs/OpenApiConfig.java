package com.mts.spotmerest.configs;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.security.SecurityScheme;

import org.hibernate.cfg.Environment;
import org.springdoc.core.customizers.OpenApiCustomiser;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

import java.util.List;


@Configuration
@OpenAPIDefinition(security = {@SecurityRequirement(name = "bearer-key")})
public class OpenApiConfig {

    @Bean
    public OpenApiCustomiser customerGlobalHeaderOpenApiCustomiser() {
        return openApi -> openApi.getComponents()
                .addSecuritySchemes("bearer-key",
                        new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT"));
    }

    private final String devUrl = (String)System.getenv("REST_ORIGIN").toString();
    
    private final String port = (String)System.getenv("CUSTOM_PORT_STR").toString();
    // @Autowired
    // private Environment env;

    String serverPort=String.valueOf(port.toCharArray());

    // private String serverPortString= serverPort.toString();

    String localHost="http://localhost:";

    private String localUrlString= localHost.concat(serverPort);

    @Value("https://rest.spot-me-app.com")
    private String prodUrl;

    @Bean
    public OpenAPI myOpenAPI() {

        Server devServer = new Server();
        devServer.setUrl(devUrl);
        devServer.setDescription("Server URL");

        Server localServer = new Server();
        localServer.setUrl(localUrlString);
        localServer.setDescription("Local URL");

        Contact contact = new Contact();
        contact.setEmail("magustechsolutions@gmail.com");
        contact.setName("Magus Tech Solutions");


        Info info = new Info()
                .title("SpotMe Friends Service API")
                .version("1.0")
                .contact(contact)
                .description("This API exposes endpoints to manage tutorials.").termsOfService("https://www.bezkoder.com/terms");


        return new OpenAPI().info(info).servers(List.of(devServer,localServer));
    }
}