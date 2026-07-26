# GitHub Organisation Access Report

## Overview

This project is a Spring Boot REST API that generates an aggregated report of GitHub organisation members and the repositories they can access.

Given a GitHub organisation name, the application:

1. Fetches all repositories belonging to the organisation.
2. Retrieves collaborators for each repository.
3. Aggregates the data by user.
4. Returns a report showing each user and the repositories they have access to, along with their access role.

---

## Technology versions

- Java 25
- Spring Boot 4.0.1

---

# How to Run the Project

## 1. Clone the repository

```bash
git clone <repository-url>
cd <project-folder>
```

## 2. Configure GitHub Personal Access Token

Create or update the `application.yml` file with your GitHub configuration.

```yaml
github:
  api:
    url: https://api.github.com
    token: YOUR_GITHUB_PERSONAL_ACCESS_TOKEN
```

Replace `YOUR_GITHUB_PERSONAL_ACCESS_TOKEN` with your GitHub Personal Access Token.

## 3. Build the project

```bash
mvn clean install
```

## 4. Run the application

```bash
mvn spring-boot:run
```

or run the main Spring Boot application from your IDE.

The application starts on:

```
http://localhost:8080
```

---

# Authentication Configuration

The application authenticates requests to the GitHub REST API using a **GitHub Personal Access Token (PAT)**.

The token is configured in `application.yml`.


# API Endpoint

Generate an access report for an organisation.

### Request

Example:

```
GET http://localhost:8080/report/octokit
```

# Assumptions

- The configured GitHub Personal Access Token has sufficient permissions to access the organisation's repositories and collaborators.
- Users are identified uniquely by their GitHub login.
- The application is intended as a reporting service and does not modify any GitHub resources.

