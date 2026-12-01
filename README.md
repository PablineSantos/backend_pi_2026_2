# backend_pi_2026_2

API Spring Boot do Museu Interativo da Computação.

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

Os endpoints abaixo estão planejados e ainda não foram implementados.

| Método | Caminho | Descrição | Respostas |
|---|---|---|---|
| POST | /api/sessoes | Abre uma sessão | 201, 400 |
| POST | /api/interacoes | Registra um evento | 201, 400, 404 |
| POST | /api/interacoes/lote | Registra vários eventos | 201, 400 |
| GET | /api/interacoes?sessao=&tipo= | Consulta interações | 200 |
| GET | /api/relatorios/resumo | Contagem por tipo, período e eixo | 200 |

## Modelo de dados

Cada interação registra:

- data e hora
- tipo de evento
- tela ou fase
- sessão
