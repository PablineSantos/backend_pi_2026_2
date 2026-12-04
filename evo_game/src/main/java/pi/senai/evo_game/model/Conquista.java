package pi.senai.evo_game.model;

import java.util.Arrays;

public enum Conquista {

    HELLO_WORLD("Hello, World!", "Pegar o primeiro artefato", Raridade.COMUM),
    CURADOR_DO_SILICIO("Curador do Silício", "Pegar os 10 artefatos (incluindo os 4 marcos brasileiros)", Raridade.EPICA),
    VISITA_GUIADA("Visita Guiada", "Ler a primeira ficha do museu", Raridade.COMUM),
    RTFM("RTFM: Leu o Manual Inteiro", "Ler as 21 fichas do museu (artefatos e eras)", Raridade.RARA),
    UPTIME_99_9("Uptime 99.9%", "Atravessar um setor inteiro sem morrer", Raridade.RARA),
    KERNEL_PANIC_ZERO("Kernel Panic Zero", "Terminar o jogo sem morrer nenhuma vez", Raridade.EPICA),
    CTRL_ALT_DEL("Ctrl+Alt+Del", "Morrer 10 vezes numa mesma partida", Raridade.COMUM),
    OVERCLOCK_EXTREMO("Overclock Extremo", "Terminar o jogo em menos de 8 minutos", Raridade.EPICA),
    MIGRACAO_DE_SISTEMA("Migração de Sistema em Produção", "Passar por 4 eras diferentes durante um único pulo", Raridade.RARA),
    INCOMPATIBILIDADE_RETROATIVA("Incompatibilidade Retroativa", "Pegar um artefato estando numa era mais antiga que a invenção dele", Raridade.RARA),
    FISICA_DE_OSCILOSCOPIO_1958("Física de Osciloscópio (1958)", "Fazer um salto longo na parábola fixa de 1958", Raridade.COMUM),
    ISTO_E_SO_UM_COMENTARIO_1977("Isto É Só um Comentário // (1977)", "Atravessar uma parede de comentário // em 1977", Raridade.COMUM),
    JANELAS_DE_PALO_ALTO_1984("Subindo nas Janelas de Palo Alto (1984)", "Ficar em pé sobre a janela da interface gráfica de 1984", Raridade.COMUM),
    REFLEXO_ANTI_POPUP_1995("Reflexo Anti-Pop-up (1995)", "Fechar o pop-up de 1995 em menos de 0,8 segundo", Raridade.RARA),
    ESCOLHIDO_DA_MATRIX_1999("Escolhido da Matrix (1999)", "Atravessar os lasers usando o Bullet Time", Raridade.RARA),
    ONDE_FOI_PARAR_O_RELEVO_2013("Onde Foi Parar o Relevo? (2005 → 2013)", "Trocar para 2013 e passar através do botão brilhante da Web 2.0", Raridade.RARA),
    CAMINHANDO_NO_VIDRO_ESPACIAL_2026("Caminhando no Vidro Espacial (2026)", "Atravessar o abismo dos painéis de vidro de 2026 sem cair", Raridade.COMUM);

    public enum Raridade {
        COMUM, RARA, EPICA
    }

    private final String nome;
    private final String descricao;
    private final Raridade raridade;

    Conquista(String nome, String descricao, Raridade raridade) {
        this.nome = nome;
        this.descricao = descricao;
        this.raridade = raridade;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public Raridade getRaridade() {
        return raridade;
    }

    public static boolean existe(String codigo) {
        return Arrays.stream(values()).anyMatch(conquista -> conquista.name().equals(codigo));
    }
}
