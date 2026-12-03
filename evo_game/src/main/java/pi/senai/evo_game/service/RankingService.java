package pi.senai.evo_game.service;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pi.senai.evo_game.dto.RankingResponse;
import pi.senai.evo_game.repository.PlacarRepository;

@Service
public class RankingService {

    private final PlacarRepository placares;

    public RankingService(PlacarRepository placares) {
        this.placares = placares;
    }

    @Transactional(readOnly = true)
    public List<RankingResponse> listar() {
        Sort ordem = Sort.by(Sort.Order.asc("tempo"), Sort.Order.asc("mortes"));
        return placares.findAll(ordem).stream().map(RankingResponse::from).toList();
    }
}
