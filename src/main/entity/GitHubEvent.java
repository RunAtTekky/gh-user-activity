package entity;

public record GitHubEvent(EventType type, String actor, String repoName, String payloadRef) {
}
