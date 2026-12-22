package com.rounak.keka.client;

import com.rounak.keka.model.Todo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

// Lombok logger
@Slf4j
// Spring creates one instance and injects it where needed
@Component
public class TodoClient {

    // the RestClient bean from HttpClientConfig (with timeouts)
    private final RestClient restClient;

    // constructor injection: Spring passes the RestClient bean here
    public TodoClient(RestClient restClient) {
        this.restClient = restClient;
    }

    // calls the outside API and turns the JSON into a Todo
    public Todo getTodo(int id) {
        log.info("Calling todo API for id={}", id);
        try {
            Todo todo = restClient.get()
                    .uri("https://jsonplaceholder.typicode.com/todos/{id}", id)
                    .retrieve()
                    .body(Todo.class);
            log.info("Todo API returned id={}", id);
            return todo;
        } catch (RestClientException e) {
            // timeout, connection error or 4xx/5xx from the other service
            log.error("Todo API failed for id={}", id, e);
            throw e;
        }
    }
}