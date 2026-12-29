package com.example.jenkinspractice.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingServiceTest {

    private final GreetingService service = new GreetingService();

    @Test
    void greetsNamedUser() {
        assertEquals("Hello, Hemant!", service.greet("Hemant"));
    }

    @Test
    void defaultsWhenNameIsMissing() {
        assertEquals("Hello, World!", service.greet(null));
    }

    @Test
    void defaultsWhenNameIsBlank() {
        assertEquals("Hello, World!", service.greet("   "));
    }

    @Test
    void trimsName() {
        assertEquals("Hello, Hemant!", service.greet("  Hemant  "));
    }
}
