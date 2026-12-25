package network;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class FetchGitHubActivity {

  private String username;
  private static final HttpClient CLIENT = HttpClient.newBuilder()
          .connectTimeout(Duration.ofSeconds(10))
          .build();

  public FetchGitHubActivity() {
    this("RunAtTekky");
  }

  public FetchGitHubActivity(String username) {
    this.username = username;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String fetchRecentActivity() {
    return fetchRecentActivity(username);
  }

  public String fetchRecentActivity(String username) {
    return fetchGitHubEventsForUser(username);
  }

  private String fetchGitHubEventsForUser(String username) {
    String gitHubEventsApi = String.format("https://api.github.com/users/%s/events", username);

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(gitHubEventsApi))
            .header("Accept", "application/json")
            .GET()
            .build();

    HttpResponse<String> response;
    try {
      response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
    } catch (IOException | InterruptedException e) {
      throw new RuntimeException(e);
    }

    return response.body();
  }
}
