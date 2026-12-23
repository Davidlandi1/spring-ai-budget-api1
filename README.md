# API Inteligente de Orçamento (Spring Boot)

Projeto desenvolvido para o desafio **Desenvolvendo sua API Inteligente com Reconhecimento de Fala e Spring Boot** da DIO. A aplicação disponibiliza uma API REST para gestão de receitas e despesas com interpretação de comandos de texto/voz simulados e cálculo automático de resumo financeiro.

## O que o projeto faz
- Permite registrar, listar (com filtros por tipo ou categoria) e remover transações financeiras (`INCOME` e `EXPENSE`).
- Disponibiliza o endpoint `/transactions/voice-command` para interpretar comandos em linguagem natural (por exemplo, *"Gastei 45,50 no almoço"* ou *"Recebi salário 3500"*), extrair o valor numérico, classificar automaticamente o tipo e a categoria e persistir a transação.
- Oferece um resumo consolidado do orçamento com total de receitas, total de despesas, saldo atual e número de transações.

## Melhorias implementadas
- **Validação de dados e tratamento global de erros:** validações com Bean Validation (`@NotBlank`, `@NotNull`, `@Positive`) e `GlobalExceptionHandler` para devolver respostas JSON claras em caso de dados inválidos (HTTP `400`).
- **Endpoint de resumo financeiro:** criação do endpoint `GET /transactions/summary` para consolidar entradas, saídas e saldo em tempo real.
- **Filtros na listagem:** suporte a parâmetros opcionais `type` e `category` em `GET /transactions`.

## Tecnologias utilizadas
- Java 25
- Spring Boot 3.5.16
- Spring Web
- Spring Data JPA
- Bean Validation
- Banco de dados H2 em memória
- Maven

## Como executar a aplicação
1. Clone o repositório:
   ```bash
   git clone [https://github.com/Davidlandi1/spring-ai-budget-api1.git](https://github.com/Davidlandi1/spring-ai-budget-api1.git)
