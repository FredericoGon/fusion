# fusion

A Spring Boot app that reads fusion requests from Kafka, turns a Marvel character into an AI image prompt, and stores the result for lookup over REST.

It is also a realistic Java 21 and Spring Boot project for trying out development tools: a small backend with a REST API, persistence, messaging and generated code.

## Run it

You need JDK 21. No API keys, Kafka broker or database are needed to build, test or start it.

```bash
./mvnw test
./mvnw spring-boot:run
```

Look up a result by its transaction ID, which the app logs when a fusion finishes:

```bash
curl -i http://localhost:8080/api/fusion/by-transaction/1
```

The API description is generated from the code: Swagger UI at http://localhost:8080/swagger-ui.html, and the OpenAPI document at http://localhost:8080/v3/api-docs.

To process real requests, run a Kafka broker on `localhost:9092` and send messages like [requestExample.json](src/main/resources/templates/requestExample.json) to the `fusion.requests` topic, copy `.env.example` to `.env` and fill in the keys, and point `image.api.url` in `application.properties` at a real model. Without a broker the app keeps logging connection warnings. Without a working image API each fusion is stored as `FAILED`.

## Coding standards

The project follows [Númenor](https://github.com/FredericoGon/numenor); see [docs/coding-standards.md](docs/coding-standards.md). The check needs Node 22 or later as well as JDK 21, and runs the tests too:

```bash
npm ci
npm run check
```

## Make a private copy for a trial

Agents and tools that change code should work on a throwaway copy, never on this repository. This makes one whose `origin` is a folder on your computer, so a push can't reach GitHub:

```bash
mkdir -p ~/trials/fusion && cd ~/trials/fusion
git clone --bare https://github.com/FredericoGon/fusion.git origin.git
git clone origin.git app && cd app
npm ci && npm run check
```

Delete `~/trials/fusion` when you are done.

### With Isengard

[Isengard](https://github.com/FredericoGon/palantir/tree/main/engine) runs agents on tickets. These steps are for Linux with `bwrap`, in the copy's `app` folder.

1. Install it and tell it how to prepare and check the project. This example uses Codex:

   ```bash
   npm install --save-dev --save-exact @fredericogon/isengard
   mkdir -p .isengard .sandcastle .scratch/trial/issues
   cat > .isengard/config.json <<'EOF'
   {
     "providers": [{ "name": "codex" }],
     "setup": ["npm ci", "./mvnw -B -q -DskipTests test-compile"],
     "check": ["npm run check"]
   }
   EOF
   ```

2. Keep Maven's downloads between commands. Each command in the sandbox starts with an empty `/home/<you>`, where Java looks for `~/.m2`, so without this every check downloads everything again:

   ```bash
   echo 'MAVEN_ARGS=-Dmaven.repo.local=/home/agent/.m2/repository' > .sandcastle/.env
   printf '%s\n' .sandcastle/.env .sandcastle/logs/ .sandcastle/worktrees/ >> .gitignore
   ```

3. Isengard opens pull requests with `gh`, which has no repository to use here. Put a stand-in first on your `PATH`, and keep Isengard's own files out of your home:

   ```bash
   mkdir -p ../bin ../isengard-home
   cat > ../bin/gh <<'EOF'
   #!/bin/sh
   case "$1 $2" in
     "repo view") echo '{"visibility":"PRIVATE"}' ;;
     "pr list") echo '[]' ;;
     "pr create") echo 'https://github.com/example/trial/pull/1' ;;
     *) exit 1 ;;
   esac
   EOF
   chmod +x ../bin/gh
   export PATH="$(realpath ../bin):$PATH" ISENGARD_HOME="$(realpath ../isengard-home)"
   npx --no isengard login codex
   ```

4. Write a ticket in `.scratch/trial/issues/01-<name>.md`, commit, push and run it:

   ```markdown
   # 01: What to add

   **What to build:** One or two sentences.

   **Blocked by:** None

   **Status:** ready-for-agent

   - [ ] Something that can be checked
   ```

   ```bash
   git add -A && git commit -m "Set up the trial" && git push
   npx --no isengard run trial/01
   ```

The result is a branch, `sandcastle/trial/01-<name>`, in the copy and its `origin.git`.
