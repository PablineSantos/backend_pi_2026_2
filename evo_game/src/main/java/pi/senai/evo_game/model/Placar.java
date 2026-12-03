package pi.senai.evo_game.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "placar")
public class Placar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "jogador_id", nullable = false)
    private Jogador jogador;

    @Column(nullable = false)
    private int moedas;

    @Column(nullable = false)
    private int tempo;

    @Column(nullable = false)
    private int mortes;

    @ElementCollection
    @CollectionTable(name = "placar_conquista", joinColumns = @JoinColumn(name = "placar_id"))
    @Column(name = "conquista", nullable = false, length = 100)
    private List<String> conquistas = new ArrayList<>();

    protected Placar() {
    }

    public Placar(Jogador jogador, int moedas, int tempo, int mortes, List<String> conquistas) {
        this.jogador = jogador;
        this.moedas = moedas;
        this.tempo = tempo;
        this.mortes = mortes;
        this.conquistas = new ArrayList<>(conquistas);
    }

    public Long getId() {
        return id;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public int getMoedas() {
        return moedas;
    }

    public void setMoedas(int moedas) {
        this.moedas = moedas;
    }

    public int getTempo() {
        return tempo;
    }

    public void setTempo(int tempo) {
        this.tempo = tempo;
    }

    public int getMortes() {
        return mortes;
    }

    public void setMortes(int mortes) {
        this.mortes = mortes;
    }

    public List<String> getConquistas() {
        return conquistas;
    }

    public void setConquistas(List<String> conquistas) {
        this.conquistas.clear();
        this.conquistas.addAll(conquistas);
    }
}
