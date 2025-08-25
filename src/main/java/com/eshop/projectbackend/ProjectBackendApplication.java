package com.eshop.projectbackend;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;



@SpringBootApplication
public class ProjectBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectBackendApplication.class, args);
	}
}

//@Configuration
//class Corsconfig {
//	@Bean
//	public WebMvcConfigurer corsConfigurer() {
//		return new WebMvcConfigurer() {
//			@Override
//			public void addCorsMappings(CorsRegistry registry) {
//				registry.addMapping("/public/product") // Replace with your actual endpoint
//						.allowedOrigins("http://localhost:5173") // Replace with the actual origin of your front-end application
//						.allowedMethods("GET", "POST", "PUT", "DELETE")
//						.allowedHeaders("Content-Type");
//			}
//		};
//	}
//}


