package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@SpringBootApplication
@RestController
public class App {
    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @GetMapping("/api/java/health")
    public Map<String,String> health() {
        return Map.of("service","java","status","ok");
    }

    @GetMapping("/api/java/tasks")
    public List<Map<String,Object>> tasks() {
        return List.of(Map.of("id",1,"title","Java Task"));
    }
}
