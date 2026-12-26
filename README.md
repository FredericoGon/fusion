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

[Isengard](https://github.com/FredericoGon/palantir/tree/main/engine) runs agents on tickets. Here they run in Docker, on Linux or a Mac, with [Colima](https://github.com/abiosoft/colima) as the engine. [.sandcastle/Dockerfile](.sandcastle/Dockerfile) holds what an agent needs: JDK 21, Node 22 and Claude Code, the only agent Isengard runs in Docker. Work in the copy's `app` folder.

1. Start Docker and build the image. The name must be `sandcastle:` plus the folder's name. The image takes about 2 GB of disk space:

   ```bash
   colima start
   docker build --build-arg AGENT_UID=$(id -u) --build-arg AGENT_GID=$(id -g) -t sandcastle:app .sandcastle
   ```

   On Linux, start Colima only when `/dev/kvm` exists: without hardware virtualisation, which is a BIOS setting, it is very slow and can crash. If `docker` can't find the engine, run `export DOCKER_CONTEXT=colima` first. Colima shares only your home folder with containers, so keep the copy inside it.

2. Install Isengard and tell it how to prepare and check the project:

   ```bash
   npm install --save-dev --save-exact @fredericogon/isengard
   mkdir -p .isengard .scratch/trial/issues
   cat > .isengard/config.json <<'EOF'
   {
     "sandbox": "docker",
     "providers": [{ "name": "claude-code" }],
     "setup": ["npm ci", "./mvnw -B -q -DskipTests test-compile"],
     "check": ["npm run check"]
   }
   EOF
   ```

3. Give the agent a sign-in. Run `claude setup-token`, then put the token it prints in `.sandcastle/.env`, which Git ignores:

   ```bash
   cp .sandcastle/.env.example .sandcastle/.env
   ```

4. Isengard opens pull requests with `gh`, which has no repository to use here. Put a stand-in first on your `PATH`, and keep Isengard's own files out of your home:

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
   ```

5. Write a ticket in `.scratch/trial/issues/01-<name>.md`, commit, push and run it:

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
