# MyFirstApi

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-brightgreen)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36)

My first REST API built with **Spring Boot**. The goal of this project is to learn the basics of how a Spring application receives HTTP requests and returns responses: controllers, `@GetMapping`, `@PostMapping` and `@RequestBody`.

## Endpoints

| Method | Path | Body | Response |
| --- | --- | --- | --- |
| `GET` | `/hello` | none | `Hello, World to my First API!` |
| `POST` | `/sayHello` | plain text, e.g. `Derek` | `Hello, Derek` |

## Requirements

- Java 21 or newer
- Maven is optional: the repository includes the Maven Wrapper (`mvnw`)

## Run locally

```bash
./mvnw spring-boot:run        # Linux / macOS
mvnw.cmd spring-boot:run      # Windows
```

The API starts on <http://localhost:8080>.

## Try it

```bash
curl http://localhost:8080/hello
# Hello, World to my First API!

curl -X POST http://localhost:8080/sayHello \
     -H "Content-Type: text/plain" \
     -d "Derek"
# Hello, Derek
```

You can also send the same requests from Postman.

## Run the tests

```bash
./mvnw test
```

The tests use `MockMvc` to call `GET /hello` and `POST /sayHello` and check their responses, without starting a real server.

## What I learned

- `@SpringBootApplication` marks the entry point and enables auto-configuration.
- `@RestController` turns a class into a controller whose methods return the response body directly.
- `@GetMapping` and `@PostMapping` map HTTP methods and paths to Java methods.
- `@RequestBody` binds the body of the request to a method parameter.

## Author

Developed by [DQVA05](https://github.com/DQVA05).
