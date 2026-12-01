package pi.senai.evo_game.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pi.senai.evo_game.model.Jogador;

public interface JogadorRepository extends JpaRepository<Jogador, Long> {

    boolean existsByNomeIgnoreCase(String nome);

    boolean existsByNomeIgnoreCaseAndIdNot(String nome, Long id);
}
