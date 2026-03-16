package com.example.resttemplate.service;

import com.example.resttemplate.dto.Post;
import com.example.resttemplate.dto.PostRequest;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RestTemplateExampleService {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com/posts";

    private final RestTemplate restTemplate;

    public RestTemplateExampleService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Post getForObjectExample(int id) {
        return restTemplate.getForObject(BASE_URL + "/{id}", Post.class, id);
    }

    public ResponseEntity<Post> getForEntityExample(int id) {
        return restTemplate.getForEntity(BASE_URL + "/{id}", Post.class, id);
    }

    public Post postForObjectExample(PostRequest request) {
        return restTemplate.postForObject(BASE_URL, request, Post.class);
    }

    public ResponseEntity<Post> postForEntityExample(PostRequest request) {
        return restTemplate.postForEntity(BASE_URL, request, Post.class);
    }

    public void putExample(int id, PostRequest request) {
        restTemplate.put(BASE_URL + "/{id}", request, id);
    }

    public void deleteExample(int id) {
        restTemplate.delete(BASE_URL + "/{id}", id);
    }

    public ResponseEntity<Post> exchangeExample(int id) {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.set("X-Demo-Header", "resttemplate-example");

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        return restTemplate.exchange(
                BASE_URL + "/{id}",
                HttpMethod.GET,
                entity,
                Post.class,
                id
        );
    }

    public ResponseEntity<List<Post>> exchangeListExample(int userId) {
        URI uri = UriComponentsBuilder
                .fromHttpUrl(BASE_URL)
                .queryParam("userId", userId)
                .build()
                .toUri();

        return restTemplate.exchange(
                uri,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<>() {
                }
        );
    }

    public String executeExample(int id) {
        RequestCallback requestCallback = request -> request.getHeaders().setAccept(List.of(MediaType.APPLICATION_JSON));

        ResponseExtractor<String> responseExtractor = response -> {
            if (response.getBody() == null) {
                return "";
            }
            return new String(response.getBody().readAllBytes());
        };

        return restTemplate.execute(BASE_URL + "/{id}", HttpMethod.GET, requestCallback, responseExtractor, id);
    }

    public ResponseEntity<Post> exchangeWithRequestEntityExample(int id) {
        RequestEntity<Void> requestEntity = RequestEntity
                .get(URI.create(BASE_URL + "/" + id))
                .header("X-Source", "RequestEntityExample")
                .accept(MediaType.APPLICATION_JSON)
                .build();

        return restTemplate.exchange(requestEntity, Post.class);
    }

    public Post getUsingMapVariablesExample(int id) {
        Map<String, Object> variables = new HashMap<>();
        variables.put("id", id);
        return restTemplate.getForObject(BASE_URL + "/{id}", Post.class, variables);
    }
}
