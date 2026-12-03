package pi.senai.evo_game.service;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pi.senai.evo_game.dto.ConquistaResponse;
import pi.senai.evo_game.exception.NaoEncontradoException;
import pi.senai.evo_game.model.Conquista;
import pi.senai.evo_game.repository.JogadorRepository;
import pi.senai.evo_game.repository.PlacarRepository;

@Service
public class ConquistaService {

    private final JogadorRepository jogadores;
    private final PlacarRepository placares;

    public ConquistaService(JogadorRepository jogadores, PlacarRepository placares) {
        this.jogadores = jogadores;
        this.placares = placares;
    }

    @Transactional(readOnly = true)
    public List<ConquistaResponse> listarDoJogador(Long jogadorId) {
        if (!jogadores.existsById(jogadorId)) {
            throw new NaoEncontradoException("Jogador " + jogadorId + " não encontrado");
        }
        Set<String> conquistadas = placares.findByJogadorId(jogadorId).stream()
                .flatMap(placar -> placar.getConquistas().stream())
                .collect(Collectors.toSet());
        return Arrays.stream(Conquista.values())
                .map(conquista -> ConquistaResponse.from(conquista, conquistadas.contains(conquista.name())))
                .toList();
    }
}
