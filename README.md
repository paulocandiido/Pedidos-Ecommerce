# Sistema de Pedidos - API REST com Spring Boot

## 1. Introdução

O presente projeto tem como objetivo o desenvolvimento de uma API REST para gerenciamento de pedidos em um sistema de e-commerce, utilizando a linguagem Java e o framework Spring Boot. A proposta visa aplicar conceitos de engenharia de software, com foco na organização do código, separação de responsabilidades e utilização de padrões de projeto.

---

## 2. Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* H2 Database
* Maven

---

## 3. Estrutura do Projeto

O projeto foi organizado em camadas, conforme apresentado a seguir:

```text id="estr1"
controller  
service  
repository  
dto  
domain/model  
strategy  
state  
```

---

## 4. Padrões de Projeto Aplicados

### 4.1 Strategy Pattern

O padrão de projeto Strategy foi empregado para a implementação do cálculo de frete.

#### Contextualização Técnica

No contexto do sistema, o valor do frete pode variar de acordo com o tipo selecionado pelo usuário, como frete aéreo ou terrestre. Com o intuito de evitar o uso excessivo de estruturas condicionais e promover maior flexibilidade, optou-se pela utilização do padrão Strategy.

#### Implementação

* Interface: FreteStrategy
* Classes concretas: FreteAereo, FreteTerrestre

Cada classe concreta é responsável por implementar sua própria lógica de cálculo de frete.

#### Benefícios

* Redução do acoplamento entre as classes
* Facilidade de manutenção
* Possibilidade de extensão do sistema com novos tipos de frete sem alterações significativas no código existente

---

### 4.2 State Pattern

O padrão de projeto State foi utilizado para gerenciar os diferentes estados de um pedido ao longo de seu ciclo de vida.

#### Contextualização Técnica

Durante sua existência, um pedido pode assumir diferentes estados, como aguardando pagamento, pago, enviado ou cancelado. Cada estado possui regras específicas quanto às operações permitidas, o que justifica a aplicação do padrão State para encapsular esses comportamentos.

#### Implementação

* Interface: EstadoPedido
* Classes concretas:

  * AguardandoPagamento
  * PagamentoEfetuado
  * Enviado
  * Cancelado

Cada estado implementa as operações disponíveis, como pagar, cancelar e enviar, de acordo com as regras de negócio.

#### Benefícios

* Eliminação de estruturas condicionais complexas
* Centralização da lógica de negócio
* Facilidade de manutenção e evolução do sistema

---

## 5. Endpoints da API

### 5.1 Criar Pedido

POST /pedido

Body:
{
"valor": 100.0,
"tipoFrete": "AEREO"
}

---

### 5.2 Listar Pedidos

GET /pedido

---

### 5.3 Buscar Pedido por ID

GET /pedido/{id}

---

### 5.4 Atualizar Pedido

PUT /pedido/{id}

Body:
{
"valor": 200.0,
"tipoFrete": "TERRESTRE"
}

---

### 5.5 Deletar Pedido

DELETE /pedido/{id}

---

### 5.6 Pagar Pedido

POST /pedido/{id}/pagar

---

### 5.7 Cancelar Pedido

POST /pedido/{id}/cancelar

---

### 5.8 Enviar Pedido

POST /pedido/{id}/enviar

---

### 5.9 Calcular Frete

GET /pedido/{id}/frete

---

## 6. Fluxo do Sistema

Fluxo principal:
Criação → Pagamento → Envio → Cálculo de frete

Fluxo alternativo:
Criação → Cancelamento

---

## 7. Testes

Os testes da aplicação foram realizados utilizando a ferramenta Postman, com o objetivo de validar o funcionamento dos endpoints, as regras de transição de estado e o cálculo de frete.

---

## 8. Conclusão

O desenvolvimento deste projeto possibilitou a aplicação prática de conceitos fundamentais da engenharia de software, com destaque para a utilização de padrões de projeto como Strategy e State.

A aplicação do padrão Strategy contribuiu para a modularização do cálculo de frete, permitindo a separação das diferentes formas de cálculo e facilitando a manutenção e expansão do sistema. Já o padrão State possibilitou um controle mais organizado e coerente do ciclo de vida do pedido, garantindo que as regras de negócio fossem respeitadas conforme o estado atual.

Adicionalmente, a estruturação do projeto em camadas favoreceu a separação de responsabilidades, tornando o código mais legível, organizado e de fácil manutenção.

Dessa forma, conclui-se que a utilização adequada de padrões de projeto e boas práticas de desenvolvimento contribui significativamente para a qualidade do software, tornando-o mais robusto, flexível e preparado para futuras evoluções.

---

## 9. Autor

Paulo Roberto Candido da Silva
