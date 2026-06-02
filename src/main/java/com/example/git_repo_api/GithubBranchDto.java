package com.example.git_repo_api;

public record GithubBranchDto(
		String name,
		Commit commit
) {

	public record Commit(String sha) {
	}
}
