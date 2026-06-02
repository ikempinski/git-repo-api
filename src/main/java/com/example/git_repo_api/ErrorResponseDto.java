package com.example.git_repo_api;

public record ErrorResponseDto(
		int status,
		String message
) {
}
