# fusion

A Spring Boot app that reads fusion requests from Kafka, turns a Marvel character into an AI image prompt, and stores the result for lookup over REST.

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
