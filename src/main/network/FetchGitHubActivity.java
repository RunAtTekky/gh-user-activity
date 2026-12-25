package network;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class FetchGitHubActivity {

  private final String username;
  private HttpClient httpClient;
  private HttpResponse<String> response;

  public FetchGitHubActivity() {
    this("RunAtTekky");
  }

  public FetchGitHubActivity(String username) {
    this.username = username;
  }

  public String fetchRecentActivity() {
    String res = callApi();
    return "This is the recent activity\n" + res;
  }

  private String callApi() {
    String apiUrl = String.format("https://api.github.com/users/%s/events", this.username);

    try {
      httpClient = HttpClient.newHttpClient();
    } catch (UncheckedIOException e) {
      throw new IllegalStateException(e);
    }

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(apiUrl))
            .header("Accept", "application/json")
            .GET()
            .build();


    try {
      response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    } catch (IOException | InterruptedException e) {
      throw new RuntimeException(e);
    }

    System.out.println("Status: " + response.statusCode());
    System.out.println("Body: " + response.body());

    return response.body();
  }
}
