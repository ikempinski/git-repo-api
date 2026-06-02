package com.example.git_repo_api;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
public class GithubRepositoryController {
    private final GithubRepositoryService githubRepositoryService;

    public GithubRepositoryController(GithubRepositoryService githubRepositoryService) {
        this.githubRepositoryService = githubRepositoryService;
    }

    @GetMapping("/github/users/{username}/repositories")
    public List<RepositoryResponseDto> getRepositories(@PathVariable String username) {
        return githubRepositoryService.getNonForkRepositoriesByOwnerName(username).stream()
                .map(RepositoryResponseDto::from)
                .toList();
    }
}