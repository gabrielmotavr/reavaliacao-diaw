package com.example.back.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Diz se a API está no ar. Já vem pronto na prova.
 *
 * GET http://localhost:8080/            (para abrir no navegador e conferir)
 * GET http://localhost:8080/api/status  (usado pelo Header do front-end)
 *
 * { "api": "online", "aplicacao": "Amigo Secreto DIAW 2026" }
 *
 * Se o selo do Header continuar "API offline" com o Spring Boot rodando,
 * o problema quase sempre é o CORS (veja config/CorsConfig.java).
 */
@RestController
public class StatusController {

    @GetMapping({"/", "/api/status"})
    public Map<String, String> status() {
        Map<String, String> resposta = new LinkedHashMap<>();
        resposta.put("api", "online");
        resposta.put("aplicacao", "Amigo Secreto DIAW 2026");
        return resposta;
    }
}
