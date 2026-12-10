import API_CONFIG from "../config/apiConfig";

export async function requisicao(caminho, opcoes = {}) {
  const url = `${API_CONFIG.BASE_URL}${caminho}`;

  const headers = opcoes.body ? { "Content-Type": "application/json" } : {};

  let resposta;

  try {
    resposta = await fetch(url, { ...opcoes, headers });
  } catch {
    throw new Error(
      `Não foi possível falar com o back-end em ${API_CONFIG.BASE_URL}. ` +
        "Confira se o Spring Boot está rodando e se o CORS libera este endereço.",
    );
  }

  if (resposta.status === 204) {
    return null;
  }

  const corpo = await resposta.json().catch(() => null);

  if (!resposta.ok) {
    throw new Error(corpo?.mensagem || `O back-end respondeu com erro ${resposta.status}.`);
  }

  return corpo;
}
