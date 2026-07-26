package com.example.repoScope.dto;

import lombok.Data;

@Data
public class GithubRepositoryDto {
    String name;
    GithubOwnerDto owner;
}
