package com.example.Eureka_Server_XetaX;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;


@EnableEurekaServer
@SpringBootApplication
public class EurekaServerXetaXApplication {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerXetaXApplication.class, args);
	}

}
