package com.terabits.deploytest;

import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
                <!doctype html>
                <html lang="pt-BR">
                  <meta charset="utf-8">
                  <title>tb-teste-gradle</title>
                  <h1>tb-teste-gradle</h1>
                  <p>Java %s</p>
                  <p>SEGREDO_TESTE definida: %s</p>
                </html>
                """.formatted(System.getProperty("java.version"), System.getenv("SEGREDO_TESTE") != null);
    }

    @GetMapping(value = "/health", produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }
}
