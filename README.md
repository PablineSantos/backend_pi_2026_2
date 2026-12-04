# backend_pi_2026_2

API Spring Boot de um jogo estilo arcade. Guarda os jogadores, as partidas de cada um e um ranking com as estatísticas.

## Escopo

- Cada jogador tem um id e um nome único, sem diferenciar maiúsculas e minúsculas.
- Cada partida registrada gera um placar, com moedas, tempo e conquistas.
- Um jogador pode ter várias partidas.
- O ranking mostra os jogadores com as estatísticas das partidas.

## Como executar com Docker (mais fácil)

Requisito: Docker Desktop aberto. Na raiz do repositório:

```
docker compose up -d --build
```

Sobe o PostgreSQL (com o banco `pi_2026`) e a API em http://localhost:8080. As tabelas são criadas na primeira subida e os dados ficam salvos no volume `pi-db`.

- O banco fica exposto na porta **5433**, para não brigar com um PostgreSQL já instalado na máquina (que usa a 5432).
- Porta 8080 ocupada? Use outra: `API_PORT=8081 docker compose up -d`.
- Ver os logs: `docker compose logs -f api` · Desligar: `docker compose down` (os dados continuam; `down -v` apaga tudo).
## Publicar no Render (com banco no Neon)

1. **Neon** (neon.tech): crie um projeto e copie a connection string do PostgreSQL.
2. **Render**: New > Blueprint, escolha este repositório (usa o `render.yaml`). Preencha:
   - `POSTGRES_URL`: `jdbc:postgresql://<host do Neon>/<banco>?sslmode=require` (a string do Neon sem usuário e senha, com `jdbc:` na frente)
   - `POSTGRES_USER` e `POSTGRES_PASSWORD`: usuário e senha do Neon
   - `CORS_ORIGINS`: endereço do front (vários separados por vírgula; aceita curinga, ex.: `https://*.onrender.com`)
3. As tabelas são criadas pelo Flyway na primeira subida. A porta vem da variável `PORT` do Render.

No plano grátis a API dorme após ~15 min sem acesso; a primeira chamada depois disso leva uns 30–50 s.

## Como executar

Requisitos: Java 25 e PostgreSQL em execução na porta 5432, com o banco `pi_2026` criado.

Configure as variáveis de ambiente:

```
export POSTGRES_URL=jdbc:postgresql://localhost:5432/pi_2026
export POSTGRES_USER=postgres
export POSTGRES_PASSWORD=<senha do banco>
```

Suba a aplicação:

```
cd evo_game
./mvnw spring-boot:run
```

Execute os testes:

```
cd evo_game
./mvnw test
```

## Endpoints

| Método | Caminho | Descrição | Respostas |
|---|---|---|---|
| POST | /api/jogadores | Cadastra um jogador com nome único | 201, 400, 409 |
| GET | /api/jogadores | Lista os jogadores | 200 |
| GET | /api/jogadores/{id} | Consulta um jogador | 200, 404 |
| PUT | /api/jogadores/{id} | Altera o nome de um jogador | 200, 400, 404, 409 |
| DELETE | /api/jogadores/{id} | Remove um jogador e seus placares | 204, 404 |
| POST | /api/jogadores/{id}/placares | Registra o placar de uma partida | 201, 400, 404 |
| GET | /api/jogadores/{id}/placares | Lista as partidas de um jogador | 200, 404 |
| GET | /api/placares/{id} | Consulta um placar | 200, 404 |
| PUT | /api/placares/{id} | Altera os dados de um placar | 200, 400, 404 |
| DELETE | /api/placares/{id} | Remove um placar | 204, 404 |
| GET | /api/jogadores/{id}/conquistas | Lista todas as conquistas, marcando as que o jogador conseguiu | 200, 404 |
| GET | /api/ranking | Lista as partidas ordenadas por tempo (menor primeiro) e depois por mortes (menor primeiro) | 200 |

As conquistas válidas estão no catálogo fixo da aplicação (`model/Conquista.java`). Um placar só aceita códigos desse catálogo, como `HELLO_WORLD` ou `KERNEL_PANIC_ZERO`.

## Modelo de dados

Jogador:

- id
- nome (único, sem diferenciar maiúsculas e minúsculas)

Placar (uma partida):

- id
- jogador
- moedas (inteiro, maior ou igual a zero)
- tempo (inteiro em segundos, maior ou igual a zero)
- mortes (inteiro, maior ou igual a zero)
- conquistas (lista de textos)
