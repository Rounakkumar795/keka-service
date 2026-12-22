package com.rounak.keka.controller;

import com.rounak.keka.client.TodoClient;
import com.rounak.keka.model.PingRequest;
import com.rounak.keka.model.PingResponse;
import com.rounak.keka.model.Todo;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Lombok: creates "private static final Logger log" for this class
@Slf4j
// REST controller: methods return JSON
@RestController
// all endpoints here start with /api
@RequestMapping("/api")
public class PingController {

    // outbound client, injected by Spring
    private final TodoClient todoClient;

    // constructor injection
    public PingController(TodoClient todoClient) {
        this.todoClient = todoClient;
    }

    // POST /api/ping; @Valid checks @NotBlank on the body
    @PostMapping("/ping")
    public ResponseEntity<PingResponse> ping(@Valid @RequestBody PingRequest request) {
        // {} is filled with request.name(); no string concatenation needed
        log.info("Ping received for name={}", request.name());
        // build the response from the request
        PingResponse response = new PingResponse("Hello " + request.name());
        // 201 Created with the JSON body
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET /api/todo/1 -> calls the outside API and returns what it got
    @GetMapping("/todo/{id}")
    public Todo getTodo(@PathVariable int id) {
        return todoClient.getTodo(id);
    }
}