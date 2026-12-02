package pi.senai.evo_game.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import pi.senai.evo_game.dto.JogadorRequest;
import pi.senai.evo_game.exception.ConflitoException;
import pi.senai.evo_game.model.Jogador;
import pi.senai.evo_game.model.Placar;
import pi.senai.evo_game.repository.JogadorRepository;
import pi.senai.evo_game.repository.PlacarRepository;

@ExtendWith(MockitoExtension.class)
class JogadorServiceTest {

    @Mock
    private JogadorRepository repository;

    @Mock
    private PlacarRepository placares;

    @InjectMocks
    private JogadorService service;

    @Test
    void criarNaoSalvaNomeJaExistenteSemDiferenciarMaiusculas() {
        when(repository.existsByNomeIgnoreCase("Ana")).thenReturn(true);

        assertThrows(ConflitoException.class, () -> service.criar(new JogadorRequest("Ana")));

        verify(repository).existsByNomeIgnoreCase("Ana");
        verify(repository, never()).save(any());
    }

    @Test
    void apagarRemoveOsPlacaresAntesDoJogador() {
        Jogador jogador = mock(Jogador.class);
        List<Placar> placaresDoJogador = List.of(mock(Placar.class));
        when(repository.findById(1L)).thenReturn(Optional.of(jogador));
        when(placares.findByJogadorId(1L)).thenReturn(placaresDoJogador);

        service.apagar(1L);

        InOrder ordem = inOrder(placares, repository);
        ordem.verify(placares).deleteAll(placaresDoJogador);
        ordem.verify(repository).delete(jogador);
    }
}
