package com.example.repoScope.service;

import com.example.repoScope.client.GithubClient;
import com.example.repoScope.dto.GithubCollaboratorDto;
import com.example.repoScope.dto.GithubRepositoryDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GithubService {

    private final GithubClient githubClient;

    private static final int PAGE_SIZE = 100;

    public List<GithubRepositoryDto> getRepositories(String org) {

        List<GithubRepositoryDto> allRepositories = new ArrayList<>();
        int page = 1;

        while (true) {

            System.out.println("Fetching page: " + page);

            List<GithubRepositoryDto> currentPageRepositories =
                    githubClient.getRepositories(org, page, PAGE_SIZE);

            allRepositories.addAll(currentPageRepositories);

            if (currentPageRepositories.size() < PAGE_SIZE) {
                break;
            }

            page++;
        }

        return allRepositories;
    }

    public List<GithubCollaboratorDto> getCollaborators(String owner, String repo) {
        return githubClient.getCollaborators(owner, repo);
    }
}
