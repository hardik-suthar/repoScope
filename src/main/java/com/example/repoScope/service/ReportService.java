package com.example.repoScope.service;

import com.example.repoScope.dto.GithubCollaboratorDto;
import com.example.repoScope.dto.GithubRepositoryDto;
import com.example.repoScope.dto.RepositoryAccessDto;
import com.example.repoScope.dto.UserAccessReportDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final GithubService githubService;

    public List<UserAccessReportDto> generateReport(String organization) {

        List<GithubRepositoryDto> repositories = githubService.getRepositories(organization);
        Map<String, List<RepositoryAccessDto>> accessMap = new HashMap<>();

        for(GithubRepositoryDto repository : repositories) {
            List<GithubCollaboratorDto> collaborators =
                    githubService.getCollaborators(
                            repository.getOwner().getLogin(),
                            repository.getName()
                    );

            for(GithubCollaboratorDto collaborator : collaborators) {
                accessMap.computeIfAbsent(
                    collaborator.getLogin(),
                        key -> new ArrayList<>()
                ).add(new RepositoryAccessDto(repository.getName(), collaborator.getRoleName()));
            }
        }

        List<UserAccessReportDto> userAccessReport = new ArrayList<>();

        for(Map.Entry<String, List<RepositoryAccessDto>> entry : accessMap.entrySet()) {
            userAccessReport.add(new UserAccessReportDto(entry.getKey(), entry.getValue()));
        }

        return userAccessReport;
    }
}
