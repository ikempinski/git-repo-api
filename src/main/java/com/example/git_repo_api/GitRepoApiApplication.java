package com.example.git_repo_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(GithubProperties.class)
public class GitRepoApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(GitRepoApiApplication.class, args);
	}

}
