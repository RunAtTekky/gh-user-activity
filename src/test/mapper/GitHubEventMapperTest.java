package mapper;

import entity.EventType;
import entity.GitHubEvent;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GitHubEventMapperTest {
  private static String firstRaw;
  private static String secondRaw;
  private static String responseFromFile;

  @BeforeAll
  static void setup() {
    try {
      String RESOURCE_PATH = "src/test/resources/";
      responseFromFile = Files.readString(Path.of(RESOURCE_PATH + "GitHubApiResponse.json"));
      firstRaw = Files.readString(Path.of(RESOURCE_PATH + "FirstRaw.json"));
      secondRaw = Files.readString(Path.of(RESOURCE_PATH + "SecondRaw.json"));
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }

  @Test
  void extractEvents() {
    String response = String.format("[%s,%s]", firstRaw, secondRaw);

    List<String> expected = List.of(firstRaw, secondRaw);
    List<String> rawEvents = GitHubEventMapper.extractEvents(response);

    assertEquals(expected, rawEvents);
  }

  @Test
  void extractEvents_blankResponse_returnsEmptyList() {
    List<String> rawEvents = GitHubEventMapper.extractEvents("");
    assertEquals(List.of(), rawEvents);
  }

  @Test
  void extractEvents_fromFile() {
    List<String> rawEvents = GitHubEventMapper.extractEvents(responseFromFile);
    assertEquals(22, rawEvents.size());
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

  @Test
  void toGitHubEvent_fromFile() {
    List<String> rawEvents = GitHubEventMapper.extractEvents(responseFromFile);

    List<GitHubEvent> gitHubEvents = rawEvents.stream()
            .map(GitHubEventMapper::toGitHubEvent)
            .toList();

    assertEquals(22, gitHubEvents.size());
    assertEquals(EventType.PUBLIC_EVENT, gitHubEvents.getFirst().type());
    assertEquals(EventType.PUSH_EVENT, gitHubEvents.get(1).type());
    assertEquals(EventType.PULL_REQUEST_EVENT, gitHubEvents.getLast().type());
  }
}