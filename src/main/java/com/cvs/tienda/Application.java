package com.cvs.tienda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
        System.out.println("Servidor ejecutándose en http://localhost:8081");
        System.out.println("Swagger: http://localhost:8081/swagger-ui.html");
        System.out.println("Consola H2: http://localhost:8081/h2-console");
    }
}
