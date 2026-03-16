package com.example.resttemplate.controller;

import com.example.resttemplate.dto.Post;
import com.example.resttemplate.dto.PostRequest;
import com.example.resttemplate.service.RestTemplateExampleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rest-template")
public class RestTemplateExampleController {

    private final RestTemplateExampleService service;

    public RestTemplateExampleController(RestTemplateExampleService service) {
        this.service = service;
    }

    @GetMapping("/get-for-object/{id}")
    public Post getForObject(@PathVariable int id) {
        return service.getForObjectExample(id);
    }

    @GetMapping("/get-for-entity/{id}")
    public Map<String, Object> getForEntity(@PathVariable int id) {
        ResponseEntity<Post> response = service.getForEntityExample(id);
        return buildEntityResponse(response);
    }

    @PostMapping("/post-for-object")
    public Post postForObject(@Valid @RequestBody PostRequest request) {
        return service.postForObjectExample(request);
    }

    @PostMapping("/post-for-entity")
    public Map<String, Object> postForEntity(@Valid @RequestBody PostRequest request) {
        ResponseEntity<Post> response = service.postForEntityExample(request);
        return buildEntityResponse(response);
    }

    @PutMapping("/put/{id}")
    public Map<String, String> put(@PathVariable int id, @Valid @RequestBody PostRequest request) {
        service.putExample(id, request);
        return Map.of("message", "PUT request sent successfully");
    }

    @DeleteMapping("/delete/{id}")
    public Map<String, String> delete(@PathVariable int id) {
        service.deleteExample(id);
        return Map.of("message", "DELETE request sent successfully");
    }

    @GetMapping("/exchange/{id}")
    public Map<String, Object> exchange(@PathVariable int id) {
        ResponseEntity<Post> response = service.exchangeExample(id);
        return buildEntityResponse(response);
    }

    @GetMapping("/exchange-list")
    public Map<String, Object> exchangeList(@RequestParam int userId) {
        ResponseEntity<List<Post>> response = service.exchangeListExample(userId);
        return buildEntityResponse(response);
    }

    @GetMapping("/execute/{id}")
    public Map<String, Object> execute(@PathVariable int id) {
        String rawBody = service.executeExample(id);
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("method", "execute");
        response.put("rawResponse", rawBody);
        return response;
    }

    @GetMapping("/request-entity/{id}")
    public Map<String, Object> requestEntity(@PathVariable int id) {
        ResponseEntity<Post> response = service.exchangeWithRequestEntityExample(id);
        return buildEntityResponse(response);
    }

    @GetMapping("/map-variables/{id}")
    public Post mapVariables(@PathVariable int id) {
        return service.getUsingMapVariablesExample(id);
    }

    private Map<String, Object> buildEntityResponse(ResponseEntity<?> response) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("statusCode", response.getStatusCode().value());
        result.put("headers", response.getHeaders());
        result.put("body", response.getBody());
        return result;
    }
}
