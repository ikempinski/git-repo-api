package com.example.git_repo_api;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ResponseStatus(HttpStatus.NOT_FOUND)
	@ExceptionHandler(GithubNotFoundException.class)
	public ErrorResponseDto handleGithubNotFoundException(GithubNotFoundException ex) {
		return new ErrorResponseDto(HttpStatus.NOT_FOUND.value(), ex.getMessage());
	}
}
