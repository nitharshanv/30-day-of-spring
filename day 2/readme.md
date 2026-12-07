## Day 2: Your First Spring Boot REST API

### Goals
- Understand the Spring Boot application entry point and auto-configuration.
- Create and run a REST controller.
- Test HTTP endpoints and inspect their responses.

### Learning plan
1. **Run the application:** Start the project and identify the main class annotated with `@SpringBootApplication`.
2. **Explore the project:** Review its dependencies and note the default server port.
3. **Create a controller:** Add a class annotated with `@RestController`.
4. **Build endpoints:** Implement `GET /api/hello` and `GET /api/greeting?name=...` using `@GetMapping` and `@RequestParam`.
5. **Test responses:** Call each endpoint with a browser, `curl`, or an API client. Check the response body and HTTP status.
6. **Practice:** Add `GET /api/items` that returns a short list of sample items.

### Key concepts
- `@SpringBootApplication` and application startup
- `@RestController` and `@GetMapping`
- Query parameters with `@RequestParam`
- Returning data as JSON

### Done when
- [ ] The application starts without errors.

- [ ] All three endpoints return the expected responses.

- [ ] I can explain how Spring routes a request to a controller method.

### Optional challenge
Return a small Java object from an endpoint and observe how Spring Boot converts it to JSON.
