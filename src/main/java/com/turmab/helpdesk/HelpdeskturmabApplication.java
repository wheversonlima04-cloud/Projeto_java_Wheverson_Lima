package com.turmab.helpdesk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main class that initializes the Spring Boot application for the Help Desk system.
 * <p>
 * The {@code @SpringBootApplication} annotation is a convenience annotation that bundles
 * {@code @Configuration}, {@code @EnableAutoConfiguration}, and
 * {@code @ComponentScan}, enabling essential Spring Boot features.
 *
 * @author Your Name (or development team name) // <-- Lembre-se de preencher
 * @version 1.0
 * @since 2025-10-06
 */
@SpringBootApplication
public class HelpdeskturmabApplication {

	/**
	 * The main entry point for executing the Spring application.
	 * <p>
	 * This method uses the {@code SpringApplication} class to launch the
	 * Spring container, which in turn configures and runs the application.
	 *
	 * @param args Command line arguments (not used in this project).
	 */
	public static void main(String[] args) {
		SpringApplication.run(HelpdeskturmabApplication.class, args);
	}

}