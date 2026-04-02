# core-library-framework

![Java 21](https://img.shields.io/badge/Java-21-007396?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.x-C71A36?logo=apachemaven&logoColor=white)
![GitHub Packages](https://img.shields.io/badge/Published-GitHub%20Packages-24292e?logo=github&logoColor=white)
![License MIT](https://img.shields.io/badge/License-MIT-green)

A reusable Java library that provides the cross-cutting building blocks every Spring Boot REST API needs — consistent response envelopes, typed exceptions, audit persistence, and trace logging — so teams wire them once across all services instead of re-implementing them per project.

---

## Components

| Class | Package | Purpose |
|---|---|---|
| `ApiResponse<T>` | `pe.resteban.core.response` | Uniform JSON envelope (`success`, `message`, `data`, `timestamp`) for every endpoint response |
| `PagedResponse<T>` | `pe.resteban.core.response` | Extends `ApiResponse<List<T>>` with pagination metadata (`page`, `size`, `totalElements`, `totalPages`) |
| `BusinessException` | `pe.resteban.core.exception` | Base unchecked exception carrying `errorCode` and `httpStatus` |
| `NotFoundException` | `pe.resteban.core.exception` | 404-typed specialisation; message is auto-built from `resourceName` + `id` |
| `ValidationException` | `pe.resteban.core.exception` | 422-typed specialisation carrying a `Map<String, String>` of field-level errors |
| `GlobalExceptionHandler` | `pe.resteban.core.web` | `@RestControllerAdvice` that maps all three exception types to `ResponseEntity<ApiResponse<?>>` — no `sendError()` |
| `AuditEntity` | `pe.resteban.core.persistence` | `@MappedSuperclass` with `createdAt`, `updatedAt`, `createdBy`; populated automatically via `@PrePersist` / `@PreUpdate` |
| `LoggingUtils` | `pe.resteban.core.logging` | Static MDC wrapper: `addTraceId`, `clearTraceId`, `getTraceId()` returning `Optional<String>` |

---

## Quick Start

### 1 — Configure authentication for GitHub Packages

GitHub Packages requires authentication even for public packages. Add your credentials to `~/.m2/settings.xml`:

```xml
<settings>
  <servers>
    <server>
      <id>github</id>
      <username>YOUR_GITHUB_USERNAME</username>
      <password>YOUR_GITHUB_PAT</password>  <!-- scope: read:packages -->
    </server>
  </servers>
</settings>
```

> The `<id>github</id>` must match the repository id in your `pom.xml`.

### 2 — Add the repository and dependency

```xml
<repositories>
  <repository>
    <id>github</id>
    <url>https://maven.pkg.github.com/resteban-pe/core-library-framework</url>
  </repository>
</repositories>

<dependencies>
  <dependency>
    <groupId>pe.resteban</groupId>
    <artifactId>core-library-framework</artifactId>
    <version>1.0.0</version>
  </dependency>
</dependencies>
```

### 3 — Register the exception handler

Import `GlobalExceptionHandler` into your Spring Boot component scan. The simplest approach is to declare it explicitly if your base package differs from `pe.resteban.core`:

```java
@SpringBootApplication
@Import(GlobalExceptionHandler.class)
public class YourApplication { ... }
```

---

## Usage Examples

### ApiResponse — uniform success and error envelopes

```java
// Success
return ApiResponse.ok(product);                        // { success: true, message: "OK", data: {...} }
return ApiResponse.ok("Product created", product);

// Error
return ApiResponse.error("Not authorised");            // { success: false, data: null }
return ApiResponse.error("Validation failed", errors); // { success: false, data: { field: "msg" } }
```

### PagedResponse — paginated collections

```java
List<Product> page = productRepository.findAll(pageable).getContent();
return PagedResponse.of(page, 0, 10, 42L);
// { success: true, data: [...], page: 0, size: 10, totalElements: 42, totalPages: 5 }
```

### NotFoundException — typed 404

```java
Product product = repository.findById(id)
    .orElseThrow(() -> new NotFoundException("Product", id));
// HTTP 404 — "Product not found with id: <id>"
```

### ValidationException — typed 422 with field errors

```java
Map<String, String> errors = new HashMap<>();
if (dto.getEmail() == null) errors.put("email", "must not be blank");
if (!errors.isEmpty()) throw new ValidationException("Validation failed", errors);
// HTTP 422 — body.data contains the field-error map
```

### GlobalExceptionHandler — automatic mapping (no extra code needed)

Once registered, all three exception types are mapped without any controller-level try/catch:

```
NotFoundException      → 404  ApiResponse (success: false)
ValidationException    → 422  ApiResponse (success: false, data: { field errors })
BusinessException      → httpStatus from exception
Exception (any other)  → 500  ApiResponse (success: false, message: "Internal server error")
```

### AuditEntity — automatic audit columns

```java
@Entity
public class Product extends AuditEntity {

    @Id @GeneratedValue
    private Long id;

    private String name;

    // createdAt and updatedAt are set automatically by @PrePersist / @PreUpdate
    // call setCreatedBy("username") before persisting
}
```

### LoggingUtils — MDC trace propagation

```java
// In a filter or interceptor — set at the start of each request
LoggingUtils.addTraceId(UUID.randomUUID().toString());

// Anywhere in the call chain
LoggingUtils.getTraceId().ifPresent(id -> log.info("Processing request {}", id));

// In a finally block or response filter — always clean up
LoggingUtils.clearTraceId();
```

> `traceId` is written to SLF4J MDC under the key `"traceId"`. Include `%X{traceId}` in your Logback pattern to have it appear in every log line automatically.

---

## consumer-demo

The [`consumer-demo/`](consumer-demo/) folder is a self-contained Spring Boot 3.2 application that depends on this library exactly as an external team would. It demonstrates:

- Resolving `pe.resteban:core-library-framework:1.0.0` from GitHub Packages
- `ProductController` returning `ApiResponse<List<String>>` and throwing `NotFoundException`
- No boilerplate response handling — the library's `GlobalExceptionHandler` covers it

```
consumer-demo/
├── pom.xml
└── src/main/java/pe/resteban/demo/
    ├── DemoApplication.java
    └── ProductController.java
```

To run locally (requires the library installed in `~/.m2`):

```bash
cd consumer-demo
mvn spring-boot:run
```

Endpoints:

| Method | Path | Response |
|---|---|---|
| `GET` | `/products` | `200` — list of 3 fake products |
| `GET` | `/products/{id}` | `200` if id ∈ {1,2,3}, `404` otherwise |

---

## Building and Publishing

### Run tests

```bash
mvn test
```

### Install to local repository

```bash
mvn install -DskipTests
```

### Publish to GitHub Packages

Requires a PAT with `write:packages` scope configured in `~/.m2/settings.xml` under server id `github`.

```bash
mvn deploy -DskipTests
```

---

## License

[MIT](LICENSE) © 2026 Roosevelt Esteban Torres

---

## Author

**Roosevelt Esteban Torres**
[github.com/resteban-pe](https://github.com/resteban-pe) · [linkedin.com/in/roosevelt-esteban](https://linkedin.com/in/roosevelt-esteban)
