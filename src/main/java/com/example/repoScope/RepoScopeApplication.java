package com.example.repoScope;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
@ConfigurationPropertiesScan
public class RepoScopeApplication {

	public static void main(String[] args) {
		SpringApplication.run(RepoScopeApplication.class, args);
	}

}
