package com.example.git_repo_api;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GithubRepositoryService {

	private final GithubClient githubClient;

	public GithubRepositoryService(GithubClient githubClient) {
		this.githubClient = githubClient;
	}

	public List<RepositoryInfo> getNonForkRepositoriesByOwnerName(String ownerUsername) {
		return githubClient.getRepositoriesByOwnerName(ownerUsername)
				.stream()
				.filter(repository -> !repository.fork())
				.map(repository -> {
					List<BranchInfo> branches = githubClient
							.getRepositoryBranches(ownerUsername, repository.name())
							.stream()
							.map(b -> new BranchInfo(b.name(), b.commit().sha()))
							.toList();
					return new RepositoryInfo(repository.name(), repository.owner().login(), branches);
				})
				.toList();
	}
}
