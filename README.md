# MCP Demo

## Overview
This repository contains a Spring Boot 3 MCP (Model Context Protocol) server built with the Spring AI toolkit. It exposes a small set of finance-oriented tools (`transfer`, `pay`, and `balance`) that can be consumed by AI agents via the MCP spec. Each tool is implemented as a strongly typed method that returns simple record-based DTOs, making the project a compact example of how to wire Java business logic into Spring AI's tool-calling infrastructure.

## Features
- Spring Boot 3.5 service preconfigured as an MCP server (`spring-ai-starter-mcp-server`).
- Three sample tools that simulate common retail banking actions and return structured responses.
- Immutable record models describing accounts, payments, transfers, and their response payloads.
- Autoconfiguration via Spring that publishes the tool set with minimal boilerplate.

## Project Structure
```
src/main/java/emg/demo/mcp/
├── McpDemoApplication.java          # Spring Boot entry point + tool registration
└── infrastructure/
    ├── model/                       # Domain records (Account, Payment, Transfer)
    ├── model/response/              # DTOs wrapping tool outputs
    └── tools/OmniaTools.java        # Tool implementations exposed to MCP clients
src/main/resources/application.properties
```

## Prerequisites
- Java 21
- Maven 3.9+

## Getting Started
```bash
mvn spring-boot:run
```
This launches the MCP server on the default port (configured by Spring Boot). MCP-compatible clients—such as OpenAI's experimental MCP integrations—can then negotiate available tools and call them directly.

To confirm the application loads correctly, run the bundled smoke test:
```bash
mvn test
```

## Tooling Primer
Spring AI discovers tool methods via the `@Tool` annotation. Each method in `OmniaTools` returns a response record that captures both the domain object and a human-readable message. When Spring Boot starts, the `McpDemoApplication#tools` bean publishes these methods to the MCP registry so that compliant agents can invoke them at runtime.

## Customization Ideas
- Replace the hard-coded sample data in `OmniaTools` with persistence-backed services or REST/gRPC integrations.
- Add new tools by introducing additional methods annotated with `@Tool` and returning custom response records.
- Expand the test suite with unit tests that cover the new tool contracts and serialization requirements.

