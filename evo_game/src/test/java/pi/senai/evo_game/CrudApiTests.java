package pi.senai.evo_game;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CrudApiTests {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void criaJogadorComNomeUnico() throws Exception {
        mvc.perform(post("/api/jogadores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jogadorJson(nomeUnico())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void nomeRepetidoSemDiferenciarMaiusculas() throws Exception {
        String nome = nomeUnico();
        criarJogador(nome);

        mvc.perform(post("/api/jogadores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jogadorJson(nome.toUpperCase())))
                .andExpect(status().isConflict());
    }

    @Test
    void nomeEhSalvoSemEspacosNasBordas() throws Exception {
        String nome = nomeUnico();
        mvc.perform(post("/api/jogadores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jogadorJson("  " + nome + "  ")))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value(nome));
    }

    @Test
    void nomeCurtoRetornaBadRequestComCampo() throws Exception {
        mvc.perform(post("/api/jogadores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jogadorJson("ab")))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value(org.hamcrest.Matchers.containsString("nome")));
    }

    @Test
    void buscaJogadorInexistenteRetornaNotFound() throws Exception {
        mvc.perform(get("/api/jogadores/999999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void idForaDoIntervaloRetornaNotFound() throws Exception {
        mvc.perform(get("/api/jogadores/99999999999999999999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void registraPlacarEListaDoJogador() throws Exception {
        long jogadorId = criarJogador(nomeUnico());

        mvc.perform(post("/api/jogadores/" + jogadorId + "/placares")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"moedas\":100,\"tempo\":30,\"mortes\":2,\"conquistas\":[\"primeira\"]}"))
                .andExpect(status().isCreated());

        mvc.perform(get("/api/jogadores/" + jogadorId + "/placares"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].moedas").value(100))
                .andExpect(jsonPath("$[0].tempo").value(30))
                .andExpect(jsonPath("$[0].mortes").value(2))
                .andExpect(jsonPath("$[0].conquistas[0]").value("primeira"));
    }

    @Test
    void placarComMoedasNegativasRetornaBadRequest() throws Exception {
        long jogadorId = criarJogador(nomeUnico());

        mvc.perform(post("/api/jogadores/" + jogadorId + "/placares")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"moedas\":-1,\"tempo\":30,\"mortes\":0}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void placarComMortesNegativasRetornaBadRequest() throws Exception {
        long jogadorId = criarJogador(nomeUnico());

        mvc.perform(post("/api/jogadores/" + jogadorId + "/placares")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"moedas\":10,\"tempo\":30,\"mortes\":-1}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void placarSemMortesRetornaBadRequest() throws Exception {
        long jogadorId = criarJogador(nomeUnico());

        mvc.perform(post("/api/jogadores/" + jogadorId + "/placares")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"moedas\":10,\"tempo\":30}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void placarComMoedasDecimaisRetornaBadRequest() throws Exception {
        long jogadorId = criarJogador(nomeUnico());

        mvc.perform(post("/api/jogadores/" + jogadorId + "/placares")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"moedas\":2.9,\"tempo\":30,\"mortes\":0}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void apagarJogadorRemoveSeusPlacares() throws Exception {
        long jogadorId = criarJogador(nomeUnico());
        long placarId = criarPlacar(jogadorId);

        mvc.perform(delete("/api/jogadores/" + jogadorId))
                .andExpect(status().isNoContent());

        mvc.perform(get("/api/placares/" + placarId))
                .andExpect(status().isNotFound());
    }

    private String nomeUnico() {
        return "jog" + UUID.randomUUID().toString().substring(0, 8);
    }

    private String jogadorJson(String nome) {
        return "{\"nome\":\"" + nome + "\"}";
    }

    private long criarJogador(String nome) throws Exception {
        String corpo = mvc.perform(post("/api/jogadores")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jogadorJson(nome)))
                .andReturn()
                .getResponse()
                .getContentAsString();
        return mapper.readTree(corpo).get("id").asLong();
    }

    private long criarPlacar(long jogadorId) throws Exception {
        String corpo = mvc.perform(post("/api/jogadores/" + jogadorId + "/placares")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"moedas\":10,\"tempo\":5,\"mortes\":0,\"conquistas\":[]}"))
                .andReturn()
                .getResponse()
                .getContentAsString();
        return mapper.readTree(corpo).get("id").asLong();
    }
}
