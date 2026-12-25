package mapper;

import entity.EventType;
import entity.GitHubEvent;

import java.util.ArrayList;
import java.util.List;

public class GitHubEventMapper {
  public static List<String> extractEvents(String response) {
    List<String> rawEvents = new ArrayList<>();

    for (int i=0; i<response.length(); i++) {
      int start = response.indexOf("{", i);
      if (start == -1) break;

      int end = findClosingBracket(response, start);

      rawEvents.add(response.substring(start, end+1));
      i = end;
    }

    return rawEvents;
  }

  private static int findClosingBracket(String text, int startingIdx) {
    for (int i=startingIdx, opening=0; i<text.length(); i++) {
      if (text.charAt(i) == '{') opening++;
      if (text.charAt(i) == '}') opening--;

      if (opening == 0) return i;
    }

    return -1;
  }

  private static final String FIELD_TYPE = "\"type\":";
  private static final String FIELD_ACTOR = "\"login\":";
  private static final String FIELD_REPO_NAME = "\"name\":";
  private static final String FIELD_REF = "\"ref\":";

  public static GitHubEvent toGitHubEvent(String rawEvent) {
    String type = extractProperty(rawEvent, FIELD_TYPE);
    String actor = extractProperty(rawEvent, FIELD_ACTOR);
    String repoName = extractProperty(rawEvent, FIELD_REPO_NAME);
    String ref = extractProperty(rawEvent, FIELD_REF);

    return new GitHubEvent(EventType.parseEventType(type), actor, repoName, ref);
  }

  // TODO: Extract property value
  private static String extractProperty(String rawEvent, String prop) {
    int idx = rawEvent.indexOf(prop);
    int end = rawEvent.indexOf(",", idx);

    return rawEvent.substring(idx + prop.length(), end).replace("\"", "").trim();
  }
}
