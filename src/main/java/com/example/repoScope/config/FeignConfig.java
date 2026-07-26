package com.example.repoScope.config;

import feign.RequestInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class FeignConfig {

    private final GithubProperties properties;

    @Bean
    public RequestInterceptor githubRequestInterceptor() {

        return template -> {
            template.header("Authorization", "Bearer " + properties.getToken());
            template.header("Accept", "application/vnd.github+json");
        };
    }
}
