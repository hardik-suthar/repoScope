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
        List<GithubCollaboratorDto> collaborators = new ArrayList<>();

        int page = 1;

        while (true) {
            List<GithubCollaboratorDto> currentPageCollaborators =
                    githubClient.getCollaborators(owner, repo, page, PAGE_SIZE);

            collaborators.addAll(currentPageCollaborators);

            if (currentPageCollaborators.size() < PAGE_SIZE) {
                break;
            }

            page++;
        }

        return collaborators;
    }
}
