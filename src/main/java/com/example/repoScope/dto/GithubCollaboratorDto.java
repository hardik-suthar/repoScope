package com.example.repoScope.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class GithubCollaboratorDto {
    private String login;

    @JsonProperty("role_name")
    private String roleName;
}
