package pi.senai.evo_game.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import pi.senai.evo_game.dto.ConquistaResponse;
import pi.senai.evo_game.service.ConquistaService;

@RestController
public class ConquistaController {

    private final ConquistaService service;

    public ConquistaController(ConquistaService service) {
        this.service = service;
    }

    @GetMapping("/api/jogadores/{jogadorId}/conquistas")
    public List<ConquistaResponse> listarDoJogador(@PathVariable Long jogadorId) {
        return service.listarDoJogador(jogadorId);
    }
}
