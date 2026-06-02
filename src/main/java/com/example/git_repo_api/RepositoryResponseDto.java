package com.example.git_repo_api;

import java.util.List;

public record RepositoryResponseDto(
		String repositoryName,
		String ownerLogin,
		List<BranchResponseDto> branches
) {
	public static RepositoryResponseDto from(RepositoryInfo repositoryInfo) {
		return new RepositoryResponseDto(
				repositoryInfo.repositoryName(),
				repositoryInfo.ownerLogin(),
				repositoryInfo.branches().stream()
						.map(b -> new BranchResponseDto(b.name(), b.lastCommitSha()))
						.toList()
		);
	}
}
