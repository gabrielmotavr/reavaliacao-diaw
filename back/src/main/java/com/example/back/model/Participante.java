package com.example.back.model;

/**
 * Representa uma pessoa que participa do amigo secreto.
 *
 * É o objeto que o front-end envia no corpo do POST (JSON) e que a API
 * devolve nas listagens:
 *
 * { "id": 1, "nome": "João Paulo", "sugestao": "Gorro de Papai Noel" }
 *
 * O construtor vazio e os setters são usados pelo Spring (Jackson) para
 * transformar o JSON recebido em um objeto Java (@RequestBody).
 */
public class Participante {

    private Long id;
    private String nome;
    private String sugestao;

    public Participante() {
    }

    public Participante(Long id, String nome, String sugestao) {
        this.id = id;
        this.nome = nome;
        this.sugestao = sugestao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSugestao() {
        return sugestao;
    }

    public void setSugestao(String sugestao) {
        this.sugestao = sugestao;
    }
}
