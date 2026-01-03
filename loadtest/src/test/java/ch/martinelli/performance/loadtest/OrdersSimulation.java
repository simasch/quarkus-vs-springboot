package ch.martinelli.performance.loadtest;

import io.gatling.javaapi.core.Assertion;
import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

public class OrdersSimulation extends Simulation {

    // Load VU count from system properties (default: 50)
    // Reference: https://docs.gatling.io/guides/passing-parameters/
    private static final int vu = Integer.getInteger("vu", 50);

    // Define HTTP configuration
    // Reference: https://docs.gatling.io/reference/script/protocols/http/protocol/
    private static final HttpProtocolBuilder httpProtocol = http
            .baseUrl("http://localhost:8080")
            .acceptHeader("application/json")
            .contentTypeHeader("application/json")
            .userAgentHeader(
                    "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36");

    // Define scenario simulating user browsing through order pages
    // Reference: https://docs.gatling.io/reference/script/core/scenario/
    private static final ScenarioBuilder scenario = scenario("Browse Orders")
            .exec(http("Get first page of orders")
                    .get("/orders?offset=0&limit=20")
                    .check(status().is(200)))
            .pause(1)
            .exec(http("Get second page of orders")
                    .get("/orders?offset=20&limit=20")
                    .check(status().is(200)))
            .pause(1)
            .exec(http("Get third page of orders")
                    .get("/orders?offset=40&limit=20")
                    .check(status().is(200)));

    // Define assertions
    // Reference: https://docs.gatling.io/reference/script/core/assertions/
    private static final Assertion responseTimeAssertion = global().responseTime().percentile3().lt(500);
    private static final Assertion failedRequestsAssertion = global().failedRequests().percent().lt(1.0);

    // Define injection profile for fair framework comparison
    // Reference: https://docs.gatling.io/reference/script/core/injection/
    {
        setUp(scenario.injectClosed(
                // Phase 1: Warmup - let JIT compiler optimize hot paths
                constantConcurrentUsers(5).during(30),

                // Phase 2: Ramp up to target load
                rampConcurrentUsers(5).to(vu).during(30),

                // Phase 3: Sustained load - main measurement phase
                constantConcurrentUsers(vu).during(120),

                // Phase 4: Stress test - find breaking point
                rampConcurrentUsers(vu).to(vu * 2).during(30),
                constantConcurrentUsers(vu * 2).during(30)
        ))
                .assertions(responseTimeAssertion, failedRequestsAssertion)
                .protocols(httpProtocol);
    }
}