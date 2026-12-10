package com.firstjava.Api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiApplication implements CommandLineRunner {
	
	@Value("${spring.datasource.url}")
    private String dbUrl;

    @Value("${server.port}")
    private String port;

	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}
	

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Base de données : " + dbUrl);
        System.out.println("API disponible sur : http://localhost:" + port);
        System.out.println("http://localhost:"+ port + "/swagger-ui.html");
    }
}
