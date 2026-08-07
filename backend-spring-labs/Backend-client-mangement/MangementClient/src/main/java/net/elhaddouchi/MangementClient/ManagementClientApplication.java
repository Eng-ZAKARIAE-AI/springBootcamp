package net.elhaddouchi.MangementClient;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ManagementClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(ManagementClientApplication.class, args);
	}

	@Bean
	CommandLineRunner run() {
		return args -> {
			System.out.println("Hello World! I come to see spring boot city");
		};
	}
}