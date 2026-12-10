import { requisicao } from "./httpClient";

export function listarParticipantes() {
  return requisicao("/api/participantes");
}

export function adicionarParticipante(participante) {
  return requisicao("/api/participantes", {
    method: "POST",
    body: JSON.stringify(participante),
  });
}

export function removerParticipante(id) {
  return requisicao(`/api/participantes/${id}`, { method: "DELETE" });
}

export function obterStatusSorteio() {
  return requisicao("/api/sorteio");
}

export function realizarSorteio() {
  return requisicao("/api/sorteio", { method: "POST" });
}

export function revelarAmigo(id) {
  return requisicao(`/api/sorteio/${id}`);
}
