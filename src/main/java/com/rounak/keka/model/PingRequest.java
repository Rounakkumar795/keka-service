package com.rounak.keka.model;

import jakarta.validation.constraints.NotBlank;

// request body; record = immutable class, Java gives constructor + getters
public record PingRequest(
        // empty or missing name -> 400
        @NotBlank String name
) { }