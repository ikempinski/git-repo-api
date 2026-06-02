package com.example.git_repo_api;

public record BranchResponseDto(
		String name,
		String lastCommitSha
) {
}
