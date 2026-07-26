package com.example.repoScope.controller;

import com.example.repoScope.dto.GithubCollaboratorDto;
import com.example.repoScope.dto.GithubRepositoryDto;
import com.example.repoScope.dto.UserAccessReportDto;
import com.example.repoScope.service.GithubService;
import com.example.repoScope.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/github/report")
public class GithubController {

    private final ReportService reportService;

    @GetMapping("/{organization}")
    public List<UserAccessReportDto> generateReport(
            @PathVariable String organization
    ) {
        return reportService.generateReport(organization);
    }
}
