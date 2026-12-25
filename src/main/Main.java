import network.FetchGitHubActivity;

void main() {
  System.out.println("Hello world");

  FetchGitHubActivity fetchGitHubActivity = new FetchGitHubActivity();

  System.out.println(fetchGitHubActivity.fetchRecentActivity());
}
