package entity;

public record GitHubEvent(EventType type, String actor, String repoName, String payloadRef) {
  public static String toMessage(GitHubEvent event) {
    return switch (event.type) {
      case PUSH_EVENT -> String.format("%s pushed into %s on repo: %s", event.actor, event.payloadRef, event.repoName);
      case PUBLIC_EVENT -> String.format("%s made repo: %s public", event.actor, event.repoName);
      case PULL_REQUEST_EVENT -> String.format("%s opened a pull request with branch %s on repo: %s", event.actor, event.payloadRef, event.repoName);
      case CREATE_EVENT -> String.format("%s created branch %s on repo: %s", event.actor, event.payloadRef, event.repoName);
      case DELETE_EVENT -> String.format("%s deleted branch %s on repo: %s", event.actor, event.payloadRef, event.repoName);
    };
  }
}
