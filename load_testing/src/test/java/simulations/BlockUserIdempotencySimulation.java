package simulations;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class BlockUserIdempotencySimulation extends Simulation {

    // Конфигурация
    private final String baseUrl = System.getProperty("baseUrl", "http://172.17.1.36:7011");
    private final String targetEmail = System.getProperty("targetEmail", "autotest.user6600@example.com");
    private final int concurrentUsers = Integer.parseInt(System.getProperty("concurrentUsers", "10"));

    HttpProtocolBuilder httpProtocol = http
            .baseUrl(baseUrl)
            .contentTypeHeader("application/json")
            .acceptHeader("application/json");

    // Запрос блокировки
    ChainBuilder blockUserRequest(String label) {
        return exec(
                http(label)
                        .post("/api/v1/user-service/block")
                        .body(StringBody(session -> String.format("{\"email\":\"%s\"}", targetEmail)))
                        .check(status().in(200, 204))
                        .check(jsonPath("$.blocked").ofBoolean().is(true))
                        .check(jsonPath("$.blockedAt").optional().saveAs("blockedAt"))
        );
    }

    // Последовательная проверка идемпотентности
    ScenarioBuilder sequentialIdempotency = scenario("Идемпотентность: последовательные вызовы")
            .exec(blockUserRequest("Block attempt 1")
                    .check(status().saveAs("status1")))
            .pause(100)
            .exec(blockUserRequest("Block attempt 2")
                    .check(status().is(session -> session.getInt("status1")))
                    .check(jsonPath("$.blockedAt").optional().is(session -> session.getString("blockedAt"))))
            .pause(100)
            .exec(blockUserRequest("Block attempt 3")
                    .check(status().is(session -> session.getInt("status1")))
                    .check(jsonPath("$.blockedAt").optional().is(session -> session.getString("blockedAt"))));

    // Параллельная проверка (гонки)
    ScenarioBuilder concurrentIdempotency = scenario("Идемпотентность: конкурентные вызовы")
            .exec(blockUserRequest("Concurrent block"));

    {
        setUp(
                sequentialIdempotency.injectOpen(atOnceUsers(1)),
                concurrentIdempotency.injectOpen(atOnceUsers(concurrentUsers))
        ).protocols(httpProtocol)
                .assertions(
                        global().failedRequests().count().is(0L),
                        details("Block attempt 2").successfulRequests().percent().is(100.0),
                        details("Block attempt 3").successfulRequests().percent().is(100.0),
                        details("Concurrent block").successfulRequests().percent().is(100.0)
                );
    }
}
