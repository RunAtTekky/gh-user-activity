package mapper;

import entity.GitHubEvent;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GitHubEventMapperTest {
  String firstRaw = "{\n" +
        "    \"id\": \"24852872179\",\n" +
        "    \"type\": \"PublicEvent\",\n" +
        "    \"actor\": {\n" +
        "      \"id\": 110292431,\n" +
        "      \"login\": \"RunAtTekky\",\n" +
        "      \"display_login\": \"RunAtTekky\",\n" +
        "      \"gravatar_id\": \"\",\n" +
        "      \"url\": \"https://api.github.com/users/RunAtTekky\",\n" +
        "      \"avatar_url\": \"https://avatars.githubusercontent.com/u/110292431?\"\n" +
        "    },\n" +
        "    \"repo\": {\n" +
        "      \"id\": 1510571311,\n" +
        "      \"name\": \"RunAtTekky/task-tracker-java\",\n" +
        "      \"url\": \"https://api.github.com/repos/RunAtTekky/task-tracker-java\"\n" +
        "    },\n" +
        "    \"payload\": {\n" +
        "\n" +
        "    },\n" +
        "    \"public\": true,\n" +
        "    \"created_at\": \"2026-12-24T19:55:31Z\"\n" +
        "  }";
  String secondRaw = "{\n" +
          "    \"id\": \"30874357264\",\n" +
          "    \"type\": \"PushEvent\",\n" +
          "    \"actor\": {\n" +
          "      \"id\": 110292431,\n" +
          "      \"login\": \"RunAtTekky\",\n" +
          "      \"display_login\": \"RunAtTekky\",\n" +
          "      \"gravatar_id\": \"\",\n" +
          "      \"url\": \"https://api.github.com/users/RunAtTekky\",\n" +
          "      \"avatar_url\": \"https://avatars.githubusercontent.com/u/110292431?\"\n" +
          "    },\n" +
          "    \"repo\": {\n" +
          "      \"id\": 1493595671,\n" +
          "      \"name\": \"RunAtTekky/advent-of-code\",\n" +
          "      \"url\": \"https://api.github.com/repos/RunAtTekky/advent-of-code\"\n" +
          "    },\n" +
          "    \"payload\": {\n" +
          "      \"repository_id\": 1493595671,\n" +
          "      \"push_id\": 55535591478,\n" +
          "      \"ref\": \"refs/heads/testing\",\n" +
          "      \"head\": \"b0b2f7f2c19e1bb56123f96fdc122e3afd8f973d\",\n" +
          "      \"before\": \"514f680e91cceb1b462f7c9043420e5669cb1814\"\n" +
          "    },\n" +
          "    \"public\": true,\n" +
          "    \"created_at\": \"2026-12-19T19:56:45Z\"\n" +
          "  }";

  String response = String.format("[%s,%s]", firstRaw, secondRaw);

  @Test
  void extractEvents() {
    List<String> expected = List.of(firstRaw, secondRaw);
    List<String> rawEvents = GitHubEventMapper.extractEvents(response);

    assertEquals(expected, rawEvents);

  }

  @Test
  void extractEvents_blankResponse_returnsEmptyList() {
    List<String> expected = List.of();
    List<String> rawEvents = GitHubEventMapper.extractEvents("");

    assertEquals(expected, rawEvents);
  }


  @Test
  void toGitHubEvent() {
    GitHubEvent gitHubEvent = GitHubEventMapper.toGitHubEvent(secondRaw);

    assertNotNull(gitHubEvent);
    assertEquals("PushEvent", gitHubEvent.type().getExplicitEventType());
    assertEquals("RunAtTekky", gitHubEvent.actor());
    assertEquals("RunAtTekky/advent-of-code", gitHubEvent.repoName());
    assertEquals("refs/heads/testing", gitHubEvent.payloadRef());
  }
}