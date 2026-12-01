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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import pi.senai.evo_game.dto.JogadorRequest;
import pi.senai.evo_game.dto.JogadorResponse;
import pi.senai.evo_game.service.JogadorService;

@RestController
@RequestMapping("/api/jogadores")
public class JogadorController {

    private final JogadorService service;

    public JogadorController(JogadorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<JogadorResponse> criar(@Valid @RequestBody JogadorRequest request) {
        JogadorResponse criado = service.criar(request);
        return ResponseEntity.created(URI.create("/api/jogadores/" + criado.id())).body(criado);
    }

    @GetMapping
    public List<JogadorResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public JogadorResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public JogadorResponse atualizar(@PathVariable Long id, @Valid @RequestBody JogadorRequest request) {
        return service.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void apagar(@PathVariable Long id) {
        service.apagar(id);
    }
}
