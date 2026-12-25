package entity;

import java.util.Arrays;

public enum EventType {
  PUSH_EVENT("PushEvent"),
  PUBLIC_EVENT("PublicEvent"),
  CREATE_EVENT("CreateEvent"),
  DELETE_EVENT("DeleteEvent"),
  PULL_REQUEST_EVENT("PullRequestEvent"),
  UNKNOWN_EVENT("UnknownEvent"),
  ;

  private final String explicitEventType;

  EventType(String explicitEventType) {
    this.explicitEventType = explicitEventType;
  }

  public String getExplicitEventType() {
    return explicitEventType;
  }

  public static EventType parseEventType(String s) {
    return Arrays.stream(values())
            .filter(e -> e.explicitEventType.equals(s))
            .findFirst()
            .orElse(UNKNOWN_EVENT);
  }
}
