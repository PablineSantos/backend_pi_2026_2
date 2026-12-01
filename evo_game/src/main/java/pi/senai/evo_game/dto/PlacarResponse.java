package pi.senai.evo_game.dto;

import java.util.List;

import pi.senai.evo_game.model.Placar;

public record PlacarResponse(Long id, Long jogadorId, int moedas, int tempo, List<String> conquistas) {

    public static PlacarResponse from(Placar placar) {
        return new PlacarResponse(
                placar.getId(),
                placar.getJogador().getId(),
                placar.getMoedas(),
                placar.getTempo(),
                List.copyOf(placar.getConquistas()));
    }
}
