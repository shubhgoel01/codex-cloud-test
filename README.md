# Codex Cloud Hello API

A minimal Spring Boot REST API that serves a greeting at `GET /api/hello`.

## Run locally

Use JDK 21 and Maven 3.6.3 or newer. In the saved Codex Cloud environment,
load the installed JDK and Maven with `source /workspace/.java-full-stack/env.sh`.

From the repository root, start the application.

```sh
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8088
```

From a second terminal, call the endpoint.

```sh
curl --fail http://localhost:8088/api/hello
```

```json
{"message":"Hello from Codex Cloud"}
```

## Build and test

`mvn clean verify` runs the JUnit suite and creates the executable JAR at
`target/codex-cloud-hello-0.0.1-SNAPSHOT.jar`. Run the JAR with the same port using:

```sh
java -jar target/codex-cloud-hello-0.0.1-SNAPSHOT.jar --server.port=8088
```
