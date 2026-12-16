# Smart Food Ordering System

A beginner-friendly Spring Boot REST API demonstrating Spring Core and dependency injection.

## Technologies
- Java 17
- Spring Boot 3.5.7
- Spring Web
- Maven

## Features
- Vegetarian and non-vegetarian food services
- `@Component` for registering Spring beans
- `@Autowired` for dependency injection
- `@Primary` for the default service
- `@Qualifier` for selecting a specific implementation
- `@Lazy` for lazy bean initialization
- `@ComponentScan` for package scanning
- REST endpoints using `@RestController` and `@GetMapping`

## Run the project

Make sure Java 17+ and Maven are installed.

```bash
mvn spring-boot:run
```

The server starts at `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/food/default` | Default food (vegetarian, because it is `@Primary`) |
| GET | `/food/veg` | Vegetarian food |
| GET | `/food/nonveg` | Non-vegetarian food |
| GET | `/food/recommendation` | Recommendation selected using `@Qualifier` |

## Example response

```json
{
  "foodType": "Vegetarian",
  "foodName": "Paneer Butter Masala",
  "price": 220,
  "availability": "Available"
}
```

## Test in a browser or Postman

Open each endpoint using `http://localhost:8080` as the base URL.
