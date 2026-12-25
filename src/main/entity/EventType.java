package entity;

public enum EventType {
  PUSH_EVENT("PushEvent"),
  PUBLIC_EVENT("PublicEvent"),
  CREATE_EVENT("CreateEvent"),
  ;

  private final String explicitEventType;

  EventType(String explicitEventType) {
    this.explicitEventType = explicitEventType;
  }

  public String getExplicitEventType() {
    return explicitEventType;
  }
}
