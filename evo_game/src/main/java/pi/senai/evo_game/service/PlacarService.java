package pi.senai.evo_game.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pi.senai.evo_game.dto.PlacarRequest;
import pi.senai.evo_game.dto.PlacarResponse;
import pi.senai.evo_game.exception.NaoEncontradoException;
import pi.senai.evo_game.exception.RequisicaoInvalidaException;
import pi.senai.evo_game.model.Conquista;
import pi.senai.evo_game.model.Jogador;
import pi.senai.evo_game.model.Placar;
import pi.senai.evo_game.repository.JogadorRepository;
import pi.senai.evo_game.repository.PlacarRepository;

@Service
public class PlacarService {

    private final PlacarRepository placares;
    private final JogadorRepository jogadores;

    public PlacarService(PlacarRepository placares, JogadorRepository jogadores) {
        this.placares = placares;
        this.jogadores = jogadores;
    }

  @Transactional
    public PlacarResponse criar(Long jogadorId, PlacarRequest request) {
        Jogador jogador = jogadores.findById(jogadorId)
                .orElseThrow(() -> new NaoEncontradoException("Jogador " + jogadorId + " não encontrado"));
        validarConquistas(request.conquistas());
        Placar placar = new Placar(jogador, request.moedas(), request.tempo(), request.mortes(), request.conquistas());
        return PlacarResponse.from(placares.save(placar));
    }
  
    @Transactional(readOnly = true)
    public List<PlacarResponse> listarDoJogador(Long jogadorId) {
        if (!jogadores.existsById(jogadorId)) {
            throw new NaoEncontradoException("Jogador " + jogadorId + " não encontrado");
        }
        return placares.findByJogadorId(jogadorId).stream().map(PlacarResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public PlacarResponse buscar(Long id) {
        return PlacarResponse.from(encontrar(id));
    }

    @Transactional
    public PlacarResponse atualizar(Long id, PlacarRequest request) {
        validarConquistas(request.conquistas());
        Placar placar = encontrar(id);
        placar.setMoedas(request.moedas());
        placar.setTempo(request.tempo());
        placar.setMortes(request.mortes());
        placar.setConquistas(request.conquistas());
        return PlacarResponse.from(placar);
    }

    @Transactional
    public void apagar(Long id) {
        placares.delete(encontrar(id));
    }

    private Placar encontrar(Long id) {
        return placares.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Placar " + id + " não encontrado"));
    }

    private void validarConquistas(List<String> conquistas) {
        for (String conquista : conquistas) {
            if (!Conquista.existe(conquista)) {
                throw new RequisicaoInvalidaException("Conquista desconhecida: " + conquista);
            }
        }
    }
}
