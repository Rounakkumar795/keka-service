package com.rounak.keka.model;

// fields we read from the outside API; JSON keys must match these names
public record Todo(int id, String title, boolean completed) { }