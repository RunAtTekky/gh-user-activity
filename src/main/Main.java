import network.FetchGitHubActivity;

void main(String[] args) {
  System.out.println("Welcome to GitHub User Activity");

  FetchGitHubActivity fetchGitHubActivity = new FetchGitHubActivity();
  if (args.length != 0) {
    fetchGitHubActivity.setUsername(args[0]);
  }

  prettyPrint(fetchGitHubActivity.fetchActivity());
}

static void prettyPrint(List<String> messages) {
  messages.forEach(System.out::println);
}
