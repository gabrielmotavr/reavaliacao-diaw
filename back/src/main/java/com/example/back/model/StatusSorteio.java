package com.example.back.model;

/**
 * Situação atual do sorteio, devolvida por GET /api/sorteio e POST /api/sorteio.
 *
 * {
 *   "realizado": true,
 *   "totalParticipantes": 6,
 *   "minimoParticipantes": 3,
 *   "dataHora": "22/11/2026 19:30"
 * }
 *
 * Quando o sorteio ainda não foi feito, "realizado" é false e "dataHora" é null.
 */
public class StatusSorteio {

    private final boolean realizado;
    private final int totalParticipantes;
    private final int minimoParticipantes;
    private final String dataHora;

    public StatusSorteio(boolean realizado, int totalParticipantes, int minimoParticipantes, String dataHora) {
        this.realizado = realizado;
        this.totalParticipantes = totalParticipantes;
        this.minimoParticipantes = minimoParticipantes;
        this.dataHora = dataHora;
    }

    public boolean isRealizado() {
        return realizado;
    }

    public int getTotalParticipantes() {
        return totalParticipantes;
    }

    public int getMinimoParticipantes() {
        return minimoParticipantes;
    }

    public String getDataHora() {
        return dataHora;
    }
}
