import { requisicao } from "./httpClient";

export async function verificarStatus() {
  try {
    const resposta = await requisicao("/api/status");
    return resposta?.api === "online";
  } catch {
    return false;
  }
}
