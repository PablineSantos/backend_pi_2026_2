CREATE UNIQUE INDEX jogador_nome_lower_uk ON jogador (lower(nome));

ALTER TABLE placar DROP COLUMN pontuacao;
ALTER TABLE placar DROP COLUMN data_hora;

ALTER TABLE placar ADD COLUMN moedas INTEGER NOT NULL DEFAULT 0 CHECK (moedas >= 0);
ALTER TABLE placar ADD COLUMN tempo INTEGER NOT NULL DEFAULT 0 CHECK (tempo >= 0);
ALTER TABLE placar ALTER COLUMN moedas DROP DEFAULT;
ALTER TABLE placar ALTER COLUMN tempo DROP DEFAULT;

CREATE TABLE placar_conquista (
    placar_id BIGINT NOT NULL REFERENCES placar (id) ON DELETE CASCADE,
    conquista VARCHAR(100) NOT NULL
);
