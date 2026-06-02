# GitHub Repository API

Spring Boot application exposing an endpoint for listing non-fork GitHub repositories for a given user.

## Stack

- Java 25
- Spring Boot 4
- Gradle with Kotlin DSL
- Spring MVC
- RestClient
- WireMock for integration tests

## Endpoint

```http
GET /github/users/{username}/repositories
```

The endpoint returns only repositories that are not forks. For each repository, it returns the repository name, owner login, and all branches with their latest commit SHA.

Example response:

```json
[
  {
    "repositoryName": "repo-one",
    "ownerLogin": "octocat",
    "branches": [
      {
        "name": "main",
        "lastCommitSha": "abc123"
      }
    ]
  }
]
```

If the GitHub user does not exist, the API returns `404`:

```json
{
  "status": 404,
  "message": "GitHub user not found: unknown-user"
}
```

## Running

```powershell
.\gradlew.bat bootRun
```

Example request:

```http
GET http://localhost:8080/github/users/octocat/repositories
```

## Tests

```powershell
.\gradlew.bat test
```