package ch.martinelli.performance.loadtest;

import io.gatling.javaapi.core.Assertion;
import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

public class OrdersSimulation extends Simulation {

    // Load VU count from system properties (default: 100)
    // Reference: https://docs.gatling.io/guides/passing-parameters/
    private static final int vu = Integer.getInteger("vu", 20);

    // Define HTTP configuration
    // Reference: https://docs.gatling.io/reference/script/protocols/http/protocol/
    private static final HttpProtocolBuilder httpProtocol = http
            .baseUrl("http://localhost:8080")
            .acceptHeader("application/json")
            .contentTypeHeader("application/json")
            .userAgentHeader(
                    "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36");

    // Define scenario with realistic user behavior
    // Reference: https://docs.gatling.io/reference/script/core/scenario/
    private static final ScenarioBuilder scenario = scenario("Browse Orders")
            .exec(http("Get first page of orders")
                    .get("/orders?offset=0&limit=20")
                    .check(status().is(200)));

    // Define assertions
    // Reference: https://docs.gatling.io/reference/script/core/assertions/
    private static final Assertion responseTimeAssertion = global().responseTime().percentile3().lt(1000);
    private static final Assertion failedRequestsAssertion = global().failedRequests().percent().lt(1.0);

    // Define injection profile and execute the test
    // Reference: https://docs.gatling.io/reference/script/core/injection/
    {
        setUp(scenario.injectClosed(
                // 2 users constantly hitting the API for 20 seconds
                constantConcurrentUsers(2).during(20)
        ))
                .assertions(responseTimeAssertion, failedRequestsAssertion)
                .protocols(httpProtocol);
    }
}