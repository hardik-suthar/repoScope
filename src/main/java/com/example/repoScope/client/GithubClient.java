package com.example.repoScope.client;

import com.example.repoScope.dto.GithubCollaboratorDto;
import com.example.repoScope.dto.GithubRepositoryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        name = "github-client",
        url = "${github.api.base-url}"
)
public interface GithubClient {

    @GetMapping("/orgs/{org}/repos")
    List<GithubRepositoryDto> getRepositories(
            @PathVariable String org,
            @RequestParam int page,
            @RequestParam("per_page") int perPage
    );

    @GetMapping("/repos/{owner}/{repo}/collaborators")
    List<GithubCollaboratorDto> getCollaborators(
            @PathVariable String owner,
            @PathVariable String repo,
            @RequestParam int page,
            @RequestParam("per_page") int perPage
    );
}
