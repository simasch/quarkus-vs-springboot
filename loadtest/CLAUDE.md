# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Gatling load testing project (Java 25) that performance tests web applications. It is part of a larger
`quarkus-vs-springboot` comparison repository and targets applications running on `http://localhost:8080`.

## Build and Run Commands

```bash
# Run all Gatling simulations
mvn gatling:test

# Run with custom virtual user count (default: 1)
mvn gatling:test -Dvu=100

# Run a specific simulation
mvn gatling:test -Dgatling.simulationClass=ch.martinelli.performance.loadtest.OrdersSimulation

# Open Gatling recorder
mvn gatling:recorder
```

## Architecture

Simulations are written using the Gatling Java DSL and located in `src/test/java/`. Each simulation extends
`io.gatling.javaapi.core.Simulation` and defines:

- **HttpProtocolBuilder**: Base URL and headers configuration
- **ScenarioBuilder**: User journey with HTTP requests
- **Assertions**: Pass/fail criteria for the test
- **Injection profile**: Virtual user load pattern (configured in instance initializer block)

Virtual user count is parameterized via `-Dvu=N` system property.
