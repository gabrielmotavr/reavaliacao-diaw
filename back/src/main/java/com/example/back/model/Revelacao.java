package com.example.back.model;

/**
 * Resposta de GET /api/sorteio/{id}: quem perguntou e quem ele(a) tirou.
 *
 * {
 *   "participante": { "id": 1, "nome": "João Paulo", "sugestao": "Gorro de Papai Noel" },
 *   "amigo":        { "id": 4, "nome": "Diego",      "sugestao": "Moletom da PUC" }
 * }
 */
public class Revelacao {

    private final Participante participante;
    private final Participante amigo;

    public Revelacao(Participante participante, Participante amigo) {
        this.participante = participante;
        this.amigo = amigo;
    }

    public Participante getParticipante() {
        return participante;
    }

    public Participante getAmigo() {
        return amigo;
    }
}
