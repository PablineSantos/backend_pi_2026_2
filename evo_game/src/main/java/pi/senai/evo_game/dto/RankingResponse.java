package pi.senai.evo_game.dto;

import java.util.List;

import pi.senai.evo_game.model.Placar;

public record RankingResponse(
        Long placarId,
        Long jogadorId,
        String nome,
        int moedas,
        int tempo,
        int mortes,
        List<String> conquistas) {

    public static RankingResponse from(Placar placar) {
        return new RankingResponse(
                placar.getId(),
                placar.getJogador().getId(),
                placar.getJogador().getNome(),
                placar.getMoedas(),
                placar.getTempo(),
                placar.getMortes(),
                List.copyOf(placar.getConquistas()));
    }
}
