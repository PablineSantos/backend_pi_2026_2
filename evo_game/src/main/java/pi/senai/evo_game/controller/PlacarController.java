package pi.senai.evo_game.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import pi.senai.evo_game.dto.PlacarRequest;
import pi.senai.evo_game.dto.PlacarResponse;
import pi.senai.evo_game.service.PlacarService;

@RestController
public class PlacarController {

    private final PlacarService service;

    public PlacarController(PlacarService service) {
        this.service = service;
    }

    @PostMapping("/api/jogadores/{jogadorId}/placares")
    public ResponseEntity<PlacarResponse> criar(@PathVariable Long jogadorId, @Valid @RequestBody PlacarRequest request) {
        PlacarResponse criado = service.criar(jogadorId, request);
        return ResponseEntity.created(URI.create("/api/placares/" + criado.id())).body(criado);
    }

    @GetMapping("/api/jogadores/{jogadorId}/placares")
    public List<PlacarResponse> listarDoJogador(@PathVariable Long jogadorId) {
        return service.listarDoJogador(jogadorId);
    }

    @GetMapping("/api/placares/{id}")
    public PlacarResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/api/placares/{id}")
    public PlacarResponse atualizar(@PathVariable Long id, @Valid @RequestBody PlacarRequest request) {
        return service.atualizar(id, request);
    }

    @DeleteMapping("/api/placares/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void apagar(@PathVariable Long id) {
        service.apagar(id);
    }
}
