package pi.senai.evo_game.dto;

import pi.senai.evo_game.model.Conquista;

public record ConquistaResponse(String codigo, String nome, String descricao, String raridade, boolean conquistada) {

    public static ConquistaResponse from(Conquista conquista, boolean conquistada) {
        return new ConquistaResponse(
                conquista.name(),
                conquista.getNome(),
                conquista.getDescricao(),
                conquista.getRaridade().name(),
                conquistada);
    }
}
