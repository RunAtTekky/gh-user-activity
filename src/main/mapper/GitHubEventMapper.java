package mapper;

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

  // TODO: Implement conversion to GitHubEvent from single rawEvent
  public static GitHubEvent toGitHubEvent(String rawEvent) {
    return null;
  }
}
