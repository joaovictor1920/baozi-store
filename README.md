# Baozi Store — API REST

Projeto acadêmico de Desenvolvimento Web Back-End. API REST para cadastro de clientes, produtos e pedidos de uma pequena loja de pão chinês.

## Tecnologias
- Java 17
- Spring Boot 3.5.9
- Spring Web
- Spring Data JPA / Hibernate
- MySQL
- Maven
- Postman

> Foi escolhida a linha Spring Boot 3.5.x com Java 17. Ela utiliza `jakarta.*` e é compatível com Java 17. Não selecione Spring Boot 4 para este pacote.

## Estrutura
- `model`: entidades JPA Cliente, Produto e Pedido
- `repository`: interfaces Spring Data JPA
- `service`: regras de criação/atualização de pedido e validação de referências
- `controller`: endpoints REST
- `dto`: dados recebidos para registrar pedido
- `postman`: coleção de testes importável
- `docs`: script SQL, diagrama UML e material de documentação

## Configuração do MySQL
1. Instale/inicie o MySQL Server.
2. Execute `docs/banco.sql` no MySQL Workbench.
3. Abra `src/main/resources/application.properties`.
4. Substitua `COLOQUE_SUA_SENHA_MYSQL` pela senha local do usuário MySQL.
5. Confirme que o banco está acessível em `localhost:3306`.

## Executar
Com JDK 17 e Maven instalados, na pasta do projeto execute:
```bash
mvn spring-boot:run
```
A API ficará em `http://localhost:8080`.

## Endpoints
Para cada entidade:
- `POST /api/{entidade}` — criar
- `GET /api/{entidade}` — listar todos
- `GET /api/{entidade}/{id}` — consultar por ID
- `PUT /api/{entidade}/{id}` — atualizar (opcional no enunciado, implementado)
- `DELETE /api/{entidade}/{id}` — excluir

Entidades: `clientes`, `produtos`, `pedidos`.

## Exemplos JSON

### Cliente
```json
{
  "nome": "João Víctor Damasceno Oliveira - RU_A_PREENCHER",
  "clienteDesde": "2026-11-29"
}
```

### Produto
```json
{
  "nome": "Pão chinês tradicional",
  "preco": 12.50,
  "estoque": true
}
```

### Pedido
O pedido recebe os identificadores do cliente e do produto já cadastrados:
```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```

## Testes no Postman
Importe `postman/Baozi-Store.postman_collection.json`. Execute primeiro o POST de Cliente e o POST de Produto. A coleção guarda os IDs retornados e os usa ao criar o Pedido. Em seguida execute os GETs. Os DELETEs são destrutivos; execute-os por último, se desejar demonstrar exclusão.

## Pendências antes da entrega
- Substituir `RU_A_PREENCHER` pelo RU verdadeiro do aluno.
- Configurar e executar o projeto em um ambiente com Java 17 e MySQL.
- Fazer os testes reais no Postman e inserir capturas de tela autênticas no PDF.
- Criar/publicar o repositório GitHub e inserir o link real no PDF.
- Revisar o PDF final com os dados e evidências reais.

Não foram incluídos prints fictícios nem resultados de execução não verificados.
