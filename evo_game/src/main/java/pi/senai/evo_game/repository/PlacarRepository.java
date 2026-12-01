package pi.senai.evo_game.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import pi.senai.evo_game.model.Placar;

public interface PlacarRepository extends JpaRepository<Placar, Long> {

    List<Placar> findByJogadorId(Long jogadorId);
}
