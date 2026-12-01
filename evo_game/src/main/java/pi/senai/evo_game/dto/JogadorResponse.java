package pi.senai.evo_game.dto;

import pi.senai.evo_game.model.Jogador;

public record JogadorResponse(Long id, String nome) {

    public static JogadorResponse from(Jogador jogador) {
        return new JogadorResponse(jogador.getId(), jogador.getNome());
    }
}
