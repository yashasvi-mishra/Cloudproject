package com.project.cloudproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.project.cloudproject.repository")
@EntityScan(basePackages = "com.project.cloudproject.entity")
public class CloudprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(CloudprojectApplication.class, args);
	}

}
