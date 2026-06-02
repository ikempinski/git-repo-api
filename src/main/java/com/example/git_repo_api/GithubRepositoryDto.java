package com.example.git_repo_api;

public record GithubRepositoryDto(
		String name,
		Owner owner,
		boolean fork
) {

	public record Owner(String login) {
	}
}
