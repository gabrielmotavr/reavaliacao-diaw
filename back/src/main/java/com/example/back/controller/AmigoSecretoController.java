package com.example.back.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.back.model.Participante;
import com.example.back.model.Revelacao;
import com.example.back.model.StatusSorteio;
import com.example.back.service.AmigoSecretoService;

import java.util.List;

/**
 * Endpoints REST do cardápio. É aqui que o front-end React "bate".
 *
 * | Método | Endpoint                           | O que faz                  | Resposta  |
 * | ------ | ---------------------------------- | -------------------------- | --------- |
 * | GET    | /api/AmigoSecretos                      | Lista todos                | 200       |
 * | GET    | /api/AmigoSecretos?nome=pão             | Busca pelo nome            | 200       |
 * | GET    | /api/AmigoSecretos?categoria=Cafés      | Filtra pela categoria      | 200       |
 * | GET    | /api/AmigoSecretos/destaques            | Destaques disponíveis      | 200       |
 * | GET    | /api/AmigoSecretos/categorias           | Categorias aceitas         | 200       |
 * | GET    | /api/AmigoSecretos/{id}                 | Busca um AmigoSecreto           | 200 / 404 |
 * | POST   | /api/AmigoSecretos                      | Cadastra                   | 201 / 400 |
 * | PUT    | /api/AmigoSecretos/{id}                 | Atualiza                   | 200 / 404 |
 * | DELETE | /api/AmigoSecretos/{id}                 | Exclui                     | 204 / 404 |
 */
@RestController
@RequestMapping("/api")
public class AmigoSecretoController {

    private final AmigoSecretoService service;

    public AmigoSecretoController(AmigoSecretoService service) {
        this.service = service;
    }

    
    @GetMapping("/participantes")
    public List<Participante> listarParticipantes(){
        return service.listar();
    }

    @PostMapping("/participantes")
    public ResponseEntity<Participante> adicionarParticipante(@RequestBody Participante amigo) {
        Participante criado = service.adicionar(amigo);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }


    @DeleteMapping("/participantes/{id}")
    public ResponseEntity<Void> removerParticipante(@PathVariable Long id) {
        service.remover(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/sorteio")
    public StatusSorteio obterStatusSorteio() {
        return service.obterStatus();
    }



    @PostMapping("/sorteio")
    public ResponseEntity<StatusSorteio> realizarSorteio() {
        StatusSorteio criado = service.sortear();
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }


    @GetMapping("/sorteio/{id}")
    public Revelacao revelarAmigo(@PathVariable Long id) {
        return service.revelar(id);
    }


}
