package pi.senai.evo_game.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record PlacarRequest(
        @NotNull @PositiveOrZero Integer moedas,
        @NotNull @PositiveOrZero Integer tempo,
        @NotNull @PositiveOrZero Integer mortes,
        List<@NotBlank @Size(max = 100) String> conquistas) {

    public PlacarRequest {
        conquistas = conquistas == null ? List.of() : conquistas;
    }
}
