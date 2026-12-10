package com.example.back.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.back.exception.DadosInvalidosException;
import com.example.back.exception.ParticipanteNaoEncontradoException;
import com.example.back.exception.RegraNegocioException;
import com.example.back.model.Participante;
import com.example.back.model.Revelacao;
import com.example.back.model.StatusSorteio;

/**
 * Regras do amigo secreto. NÃO usa banco de dados: tudo fica em memória
 * (listas e mapas Java) enquanto o Spring Boot estiver rodando.
 *
 * - Ao subir a aplicação, a lista já começa com 6 participantes.
 * - Ao reiniciar o Spring Boot, tudo volta ao estado inicial.
 * - Incluir ou remover alguém DESFAZ o sorteio (é preciso sortear de novo).
 *
 * Os métodos são synchronized porque o Spring atende várias requisições
 * ao mesmo tempo e todas mexem nas mesmas listas.
 */
@Service
public class AmigoSecretoService {

    public static final int MINIMO_PARTICIPANTES = 3;
    private static final int TAMANHO_MAXIMO_NOME = 40;
    private static final int TAMANHO_MAXIMO_SUGESTAO = 60;
    private static final DateTimeFormatter FORMATO_DATA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // Participantes cadastrados, na ordem em que foram incluídos.
    private final List<Participante> participantes = new ArrayList<>();

    // Resultado do sorteio: id de quem dá o presente -> id de quem recebe.
    private final Map<Long, Long> sorteio = new HashMap<>();

    private long proximoId = 1;
    private LocalDateTime dataHoraSorteio;

    public AmigoSecretoService() {
        incluir("João Paulo", "Gorro de Papai Noel");
        incluir("Ana Clara", "Livro de React");
        incluir("Bruno", "Caneca do Java");
        incluir("Carla", "Fone de ouvido bluetooth");
        incluir("Diego", "Moletom da PUC Minas");
        incluir("Elisa", "Caixa de chocolates");
    }

    /** Lista todos os participantes (cópia da lista, na ordem de cadastro). */
    public synchronized List<Participante> listar() {
        return new ArrayList<>(participantes);
    }

    /** Busca um participante pelo id. Lança 404 se não existir. */
    public synchronized Participante buscarPorId(Long id) {
        return participantes.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ParticipanteNaoEncontradoException(id));
    }

    /**
     * Inclui um participante a partir dos dados enviados pelo front-end.
     * Valida o nome (obrigatório, até 40 caracteres, sem repetir) e a
     * sugestão de presente (opcional, até 60 caracteres).
     * Desfaz o sorteio, se ele já tiver sido realizado.
     */
    public synchronized Participante adicionar(Participante dados) {
        if (dados == null) {
            throw new DadosInvalidosException("Envie os dados do participante.");
        }

        String nome = dados.getNome() == null ? "" : dados.getNome().trim();
        String sugestao = dados.getSugestao() == null ? "" : dados.getSugestao().trim();

        if (nome.isEmpty()) {
            throw new DadosInvalidosException("Informe o nome do participante.");
        }
        if (nome.length() > TAMANHO_MAXIMO_NOME) {
            throw new DadosInvalidosException("O nome deve ter no máximo " + TAMANHO_MAXIMO_NOME + " caracteres.");
        }
        if (sugestao.length() > TAMANHO_MAXIMO_SUGESTAO) {
            throw new DadosInvalidosException("A sugestão deve ter no máximo " + TAMANHO_MAXIMO_SUGESTAO + " caracteres.");
        }

        participantes.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .ifPresent(existente -> {
                    throw new RegraNegocioException("Já existe um participante chamado " + existente.getNome() + ".");
                });

        Participante novo = incluir(nome, sugestao);
        desfazerSorteio();
        return novo;
    }

    /** Remove o participante pelo id. Lança 404 se não existir. Desfaz o sorteio. */
    public synchronized void remover(Long id) {
        Participante participante = buscarPorId(id);
        participantes.remove(participante);
        desfazerSorteio();
    }

    /**
     * Realiza (ou refaz) o sorteio. Exige pelo menos 3 participantes.
     *
     * Embaralha a lista e cada pessoa tira a próxima da fila (a última tira
     * a primeira). Assim ninguém tira a si mesmo e todos recebem presente.
     */
    public synchronized StatusSorteio sortear() {
        if (participantes.size() < MINIMO_PARTICIPANTES) {
            throw new RegraNegocioException("São necessários pelo menos " + MINIMO_PARTICIPANTES
                    + " participantes para sortear (hoje há " + participantes.size() + ").");
        }

        List<Participante> embaralhados = new ArrayList<>(participantes);
        Collections.shuffle(embaralhados);

        sorteio.clear();
        for (int i = 0; i < embaralhados.size(); i++) {
            Participante quemDa = embaralhados.get(i);
            Participante quemRecebe = embaralhados.get((i + 1) % embaralhados.size());
            sorteio.put(quemDa.getId(), quemRecebe.getId());
        }
        dataHoraSorteio = LocalDateTime.now();

        return obterStatus();
    }

    /** Informa se o sorteio já foi feito, quantos participantes há e quando foi sorteado. */
    public synchronized StatusSorteio obterStatus() {
        boolean realizado = !sorteio.isEmpty();
        String dataHora = realizado ? dataHoraSorteio.format(FORMATO_DATA_HORA) : null;
        return new StatusSorteio(realizado, participantes.size(), MINIMO_PARTICIPANTES, dataHora);
    }

    /**
     * Revela quem o participante informado tirou no sorteio.
     * Lança 404 se o participante não existir e 409 se ainda não houve sorteio.
     */
    public synchronized Revelacao revelar(Long idParticipante) {
        Participante participante = buscarPorId(idParticipante);

        if (sorteio.isEmpty()) {
            throw new RegraNegocioException("O sorteio ainda não foi realizado.");
        }

        Participante amigo = buscarPorId(sorteio.get(idParticipante));
        return new Revelacao(participante, amigo);
    }

    private Participante incluir(String nome, String sugestao) {
        Participante participante = new Participante(proximoId++, nome, sugestao);
        participantes.add(participante);
        return participante;
    }

    private void desfazerSorteio() {
        sorteio.clear();
        dataHoraSorteio = null;
    }
}
