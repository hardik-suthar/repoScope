package com.example.repoScope.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "github.api")
public class GithubProperties {
    private String baseUrl;
    private String token;
}
