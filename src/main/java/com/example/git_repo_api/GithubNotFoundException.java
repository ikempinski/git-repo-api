package com.example.git_repo_api;

class GithubNotFoundException extends RuntimeException {

    GithubNotFoundException(String username) {
        super("GitHub user not found: " + username);
    }
}
