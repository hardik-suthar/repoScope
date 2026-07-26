package com.example.repoScope.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserAccessReportDto {
    private String username;
    private List<RepositoryAccessDto> repositories;
}
