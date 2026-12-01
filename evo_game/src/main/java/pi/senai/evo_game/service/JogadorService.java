package pi.senai.evo_game.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pi.senai.evo_game.dto.JogadorRequest;
import pi.senai.evo_game.dto.JogadorResponse;
import pi.senai.evo_game.exception.ConflitoException;
import pi.senai.evo_game.exception.NaoEncontradoException;
import pi.senai.evo_game.model.Jogador;
import pi.senai.evo_game.repository.JogadorRepository;
import pi.senai.evo_game.repository.PlacarRepository;

@Service
public class JogadorService {

    private final JogadorRepository repository;
    private final PlacarRepository placares;

    public JogadorService(JogadorRepository repository, PlacarRepository placares) {
        this.repository = repository;
        this.placares = placares;
    }

    @Transactional
    public JogadorResponse criar(JogadorRequest request) {
        validarNomeLivre(request.nome(), null);
        return JogadorResponse.from(repository.save(new Jogador(request.nome())));
    }

    @Transactional(readOnly = true)
    public List<JogadorResponse> listar() {
        return repository.findAll().stream().map(JogadorResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public JogadorResponse buscar(Long id) {
        return JogadorResponse.from(encontrar(id));
    }

    @Transactional
    public JogadorResponse atualizar(Long id, JogadorRequest request) {
        Jogador jogador = encontrar(id);
        validarNomeLivre(request.nome(), id);
        jogador.setNome(request.nome());
        return JogadorResponse.from(jogador);
    }

    @Transactional
    public void apagar(Long id) {
        Jogador jogador = encontrar(id);
        placares.deleteAll(placares.findByJogadorId(id));
        repository.delete(jogador);
    }

    private Jogador encontrar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Jogador " + id + " não encontrado"));
    }

    private void validarNomeLivre(String nome, Long id) {
        boolean ocupado = id == null
                ? repository.existsByNomeIgnoreCase(nome)
                : repository.existsByNomeIgnoreCaseAndIdNot(nome, id);
        if (ocupado) {
            throw new ConflitoException("Já existe um jogador com o nome " + nome);
        }
    }
}
