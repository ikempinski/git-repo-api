package com.example.git_repo_api;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class GithubClient {

	private final RestClient restClient;

	public GithubClient(RestClient.Builder restClientBuilder, GithubProperties githubProperties) {
		this.restClient = restClientBuilder
				.baseUrl(githubProperties.getApiUrl())
                .defaultHeader("Accept", "application/vnd.github+json")
                .defaultHeader("X-GitHub-Api-Version", "2022-11-28")
                .build();
	}

	public List<GithubRepositoryDto> getRepositoriesByOwnerName(String owner) {
		return restClient.get()
				.uri("/users/{owner}/repos", owner)
				.retrieve()
				.onStatus(status -> status.value() == 404, (request, response) -> {
					throw new GithubNotFoundException(owner);
				})
				.body(new ParameterizedTypeReference<List<GithubRepositoryDto>>() {
				});
	}

	public List<GithubBranchDto> getRepositoryBranches(String owner, String repo) {
		return restClient.get()
				.uri("/repos/{owner}/{repository}/branches", owner, repo)
				.retrieve()
				.body(new ParameterizedTypeReference<List<GithubBranchDto>>() {
				});
	}
}
