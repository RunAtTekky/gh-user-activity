# GitHub User Activity

Project idea from [roadmap.sh - GitHub User Activity](https://roadmap.sh/projects/github-user-activity)

## How to use
```shell
# Clone the repository
git clone https://github.com/RunAtTekky/gh-user-activity

# Go into repository
cd gh-user-activity

# Compile the source files
javac -d out $(fd -e java . src/main)

# Username is optional (defaults to RunAtTekky)
java -cp out Main [username]

```

## Sample Output
```md
➜  gh-user-activity git:(main) ✗ java -cp out Main
Welcome to GitHub User Activity
RunAtTekky made repo: RunAtTekky/task-tracker-java public
RunAtTekky pushed into refs/heads/testing on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/testing on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/testing on repo: RunAtTekky/advent-of-code
RunAtTekky created branch testing on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/testing on repo: RunAtTekky/advent-of-code
RunAtTekky deleted branch testing on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/main on repo: RunAtTekky/advent-of-code
RunAtTekky opened a pull request with branch testing on repo: RunAtTekky/advent-of-code
RunAtTekky opened a pull request with branch testing on repo: RunAtTekky/advent-of-code
RunAtTekky opened a pull request with branch testing on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/main on repo: RunAtTekky/advent-of-code
RunAtTekky opened a pull request with branch day-5 on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/day-5 on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/main on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/day-5 on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/day-5 on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/day-5 on repo: RunAtTekky/advent-of-code
RunAtTekky created branch day-5 on repo: RunAtTekky/advent-of-code
RunAtTekky pushed into refs/heads/main on repo: RunAtTekky/advent-of-code
RunAtTekky opened a pull request with branch day-5 on repo: RunAtTekky/advent-of-code
RunAtTekky opened a pull request with branch day-5 on repo: RunAtTekky/advent-of-code
```