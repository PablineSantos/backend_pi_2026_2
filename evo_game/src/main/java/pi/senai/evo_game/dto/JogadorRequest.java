package pi.senai.evo_game.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record JogadorRequest(
        @NotBlank @Size(min = 3, max = 30) String nome) {

    public JogadorRequest {
        nome = nome == null ? null : nome.strip();
    }
}
