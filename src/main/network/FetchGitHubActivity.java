package network;

import entity.EventType;
import entity.GitHubEvent;
import mapper.GitHubEventMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;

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

  public void setUsername(String username) {
    this.username = username;
  }

  public List<String> fetchActivity() {
    return fetchActivity(username);
  }

  public List<String> fetchActivity(String username) {
    return fetchRecentActivity(username).stream()
            .map(GitHubEvent::toMessage)
            .toList();
  }


  public List<GitHubEvent> fetchRecentActivity(String username) {
    return fetchGitHubEventsForUser(username);
  }

  private List<GitHubEvent> fetchGitHubEventsForUser(String username) {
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

    if (response.statusCode() != 200) {
      throw new RuntimeException("Fetch call failed for username: " + username);
    }

    return convertToReadableEvents(response.body());
  }

  private List<GitHubEvent> convertToReadableEvents(String response) {
    List<String> rawEvents = GitHubEventMapper.extractEvents(response);

    return rawEvents.stream()
            .map(GitHubEventMapper::toGitHubEvent)
            .filter(event -> event.type() != EventType.UNKNOWN_EVENT)
            .toList();
  }
}
