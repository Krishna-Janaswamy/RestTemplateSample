# RestTemplate Spring Boot Example

This project shows clear examples of the main `RestTemplate` methods in Spring Boot.

## Methods covered

- `getForObject`
- `getForEntity`
- `postForObject`
- `postForEntity`
- `put`
- `delete`
- `exchange`
- `execute`
- URI variables with path parameters and `Map`

## Run the project

```bash
./gradlew bootRun
```

If you already have Gradle installed globally, you can also use:

```bash
gradle bootRun
```

## Example endpoints

### GET examples

```bash
curl http://localhost:8080/api/rest-template/get-for-object/1
curl http://localhost:8080/api/rest-template/get-for-entity/1
curl "http://localhost:8080/api/rest-template/exchange-list?userId=1"
curl http://localhost:8080/api/rest-template/exchange/1
curl http://localhost:8080/api/rest-template/execute/1
curl http://localhost:8080/api/rest-template/request-entity/1
curl http://localhost:8080/api/rest-template/map-variables/1
```

### POST examples

```bash
curl -X POST http://localhost:8080/api/rest-template/post-for-object \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"title":"New title","body":"New body"}'

curl -X POST http://localhost:8080/api/rest-template/post-for-entity \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"title":"New title","body":"New body"}'
```

### PUT example

```bash
curl -X PUT http://localhost:8080/api/rest-template/put/1 \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"title":"Updated title","body":"Updated body"}'
```

### DELETE example

```bash
curl -X DELETE http://localhost:8080/api/rest-template/delete/1
```

## Notes

- The sample calls `https://jsonplaceholder.typicode.com`.
- `exchange` is useful when you need headers, HTTP method control, or generic response types.
- `execute` is the lowest-level API and gives full control over the request and response.
- Import [RestTemplateDemo.postman_collection.json](/Users/krishnajanaswamy/Documents/BackendProjects/RestTemplate/RestTemplateDemo.postman_collection.json) into Postman to test every endpoint quickly.

## Advantages of RestTemplate

- Simple and easy to learn for basic HTTP calls.
- Good for synchronous request-response communication.
- Supports common HTTP methods like `GET`, `POST`, `PUT`, and `DELETE`.
- `exchange()` gives better control over headers, request body, and response type.
- Easy to integrate in traditional Spring and Spring Boot applications.

## Limitations of RestTemplate

- It is a blocking client, so each request waits until the response comes back.
- Not ideal for high-concurrency or reactive applications.
- Spring recommends `WebClient` for newer applications and advanced use cases.
- Handling complex generic responses can be more verbose.
- Less flexible than `WebClient` for streaming and non-blocking communication.
