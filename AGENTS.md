# Project Map For AI Agents

## 1. Runtime Topology
- `src/main/java/emg/demo/mcp/McpDemoApplication.java` is the Spring Boot entry point. It registers the bean `List<ToolCallback> tools(OmniaTools omniaTools)` that publishes every annotated tool to the MCP runtime via `ToolCallbacks.from(...)`.
- The application relies on `spring-ai-starter-mcp-server`, so the MCP transport, discovery, and session lifecycle are handled by Spring AI. No additional controller code is required.
- Configuration is minimal (`application.properties` is empty). Default Spring Boot settings apply unless you add overrides.

## 2. Tool Surface
- Tools live in `src/main/java/emg/demo/mcp/infrastructure/tools/OmniaTools.java`.
- Each public method is annotated with `@Tool(name=..., description=...)`. Spring AI inspects these annotations at startup and exposes the method signature to MCP clients.
- Return types are simple record DTOs under `infrastructure/model/response`. Arguments are ordinary Java types (`BigDecimal`, `String`), so MCP serializes them automatically.
- Current tools:
  - `transfer(BigDecimal amount, String toDestination)`
  - `pay()`
  - `balance()`

## 3. Domain Model
- Records in `infrastructure/model` (`Account`, `Payment`, `Transfer`) describe the core banking entities.
- Response wrappers in `infrastructure/model/response` provide a stable schema for clients while leaving room for human messages.
- Static `of(...)` factories mirror constructor signatures; use them for consistency if you add new fields.

## 4. Adding Or Updating Tools
1. Introduce or extend any required record DTOs under `infrastructure/model` and `infrastructure/model/response`.
2. Add a method to `OmniaTools` with `@Tool`. Keep parameters serializable (records, primitives, `String`, `BigDecimal`, etc.).
3. Return a response record (create a new one if needed). Include both structured data and optional human-readable text.
4. If your tool needs collaborators (repositories, services), inject them through `OmniaTools`' constructor by annotating the class with required dependencies (`@RequiredArgsConstructor` or explicit constructor).
5. Write tests in `src/test/java/emg/demo/mcp`. Prefer Spring's `@SpringBootTest` for integration coverage or use `@ExtendWith(SpringExtension.class)` + manually instantiated `OmniaTools` for unit testing.

## 5. Build & Verification
- Run the service: `mvn spring-boot:run`
- Execute the test suite: `mvn test`
- Format/quality gates are not configured out of the box; integrate tools like Checkstyle or Spotless if needed.

## 6. Contribution Checklist
- Target Java 21 source level.
- Maintain immutable data contracts (prefer records for payloads).
- Update both README.md and this file when you introduce new tools or change the project topology.
- If you add configuration, document it in `application.properties` and describe the impact here.

