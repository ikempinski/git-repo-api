package com.example.git_repo_api;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.web.client.RestClient;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class GithubRepositoryIntegrationTest {

    private static final WireMockServer wireMockServer = new WireMockServer(0);

    @LocalServerPort
    private int port;

    private final RestClient restClient = RestClient.create();

    @BeforeAll
    static void beforeAll() {
        wireMockServer.start();
        configureFor("localhost", wireMockServer.port());
    }

    @AfterAll
    static void afterAll() {
        wireMockServer.stop();
    }

    @DynamicPropertySource
    static void registerProperties(DynamicPropertyRegistry registry) {
        registry.add("github.api-url", wireMockServer::baseUrl);
    }

    @Test
    void shouldReturnOnlyNonForkRepositoriesWithBranches() {
        stubFor(get(urlEqualTo("/users/octocat/repos"))
                .willReturn(okJson("""
                        [
                          {
                            "name": "repo-one",
                            "fork": false,
                            "owner": {
                              "login": "octocat"
                            }
                          },
                          {
                            "name": "forked-repo",
                            "fork": true,
                            "owner": {
                              "login": "octocat"
                            }
                          }
                        ]
                        """)));

        stubFor(get(urlEqualTo("/repos/octocat/repo-one/branches"))
                .willReturn(okJson("""
                        [
                          {
                            "name": "main",
                            "commit": {
                              "sha": "abc123"
                            }
                          },
                          {
                            "name": "develop",
                            "commit": {
                              "sha": "def456"
                            }
                          }
                        ]
                        """)));

        var response = restClient.get()
                .uri("http://localhost:{port}/github/users/{username}/repositories", port, "octocat")
                .retrieve()
                .body(String.class);

        assertThat(response).isEqualToIgnoringWhitespace("""
                [
                  {
                    "repositoryName": "repo-one",
                    "ownerLogin": "octocat",
                    "branches": [
                      {
                        "name": "main",
                        "lastCommitSha": "abc123"
                      },
                      {
                        "name": "develop",
                        "lastCommitSha": "def456"
                      }
                    ]
                  }
                ]
                """);

        verify(getRequestedFor(urlEqualTo("/users/octocat/repos")));
        verify(getRequestedFor(urlEqualTo("/repos/octocat/repo-one/branches")));
        verify(0, getRequestedFor(urlEqualTo("/repos/octocat/forked-repo/branches")));
    }

    @Test
    void shouldReturn404ForNotExistingGithubUser() {
        stubFor(get(urlEqualTo("/users/unknown-user/repos"))
				.willReturn(aResponse()
						.withStatus(404)
						.withHeader("Content-Type", "application/json")
						.withBody("""
                        {
                          "message": "Not Found"
                        }
                        """)));

        var response = restClient.get()
                .uri("http://localhost:{port}/github/users/{username}/repositories", port, "unknown-user")
                .exchange((request, clientResponse) -> {
                    assertThat(clientResponse.getStatusCode().value()).isEqualTo(404);
                    return clientResponse.bodyTo(String.class);
                });

        assertThat(response).isEqualToIgnoringWhitespace("""
                {
                  "status": 404,
                  "message": "GitHub user not found: unknown-user"
                }
                """);

        verify(getRequestedFor(urlEqualTo("/users/unknown-user/repos")));
    }
}
