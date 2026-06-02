package com.example.git_repo_api;

import java.util.List;

public record RepositoryInfo(
		String repositoryName,
		String ownerLogin,
		List<BranchInfo> branches
) {
}
