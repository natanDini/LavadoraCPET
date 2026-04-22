# 🧺 Sistema de Cálculo de Consumo de Energia da Lavadora

### 📌 Descrição do Projeto

Esta aplicação web foi desenvolvida utilizando **Java com Spring Boot e Thymeleaf**, com o objetivo de calcular o consumo anual de energia de uma lavadora de roupas com base nos valores mensais informados pelo usuário.

O sistema permite que o usuário informe o nome e o consumo de energia (em kWh) de cada um dos 12 meses do ano, realizando automaticamente o cálculo do total anual e identificando os meses com maior e menor consumo.

---

### 🎯 Objetivo

O principal objetivo deste projeto é aplicar conceitos de desenvolvimento web com Java, incluindo:

* Criação de aplicações com Spring Boot
* Uso do padrão MVC (Model-View-Controller)
* Integração com Thymeleaf para renderização de páginas HTML
* Manipulação de dados enviados por formulários
* Processamento de informações no backend

---

### 🛠️ Tecnologias Utilizadas

* **Java 17**
* **Spring Boot**
* **Spring Web**
* **Thymeleaf**
* **Maven**

---

### 🧱 Estrutura do Projeto

```bash
lavadora-consumo/
 └── src/
     └── main/
         ├── java/br/com/cpet/lavadora/
         │     ├── LavadoraApplication.java
         │     ├── controller/
         │     │     └── LavadoraController.java
         │     └── model/
         │           └── ConsumoForm.java
         └── resources/
               ├── templates/
               │     ├── index.html
               │     └── resultado.html
               └── application.properties
```

---

### ⚙️ Funcionamento da Aplicação

### 1. Tela Inicial

O usuário acessa a aplicação e visualiza um formulário contendo:

* Campo para o nome do aluno
* 12 campos para inserção do consumo mensal (Janeiro a Dezembro)

### 2. Processamento

Ao clicar no botão **Calcular**, os dados são enviados ao backend, onde:

* Os valores são somados para obter o consumo total anual
* É identificado o mês com maior consumo
* É identificado o mês com menor consumo

### 3. Resultado

O sistema exibe:

* Nome do aluno
* Gasto da Lavadora (kWh)
* Mês com maior consumo
* Mês com menor consumo

---

### 🧠 Lógica de Cálculo

A aplicação utiliza um vetor para armazenar os valores mensais e percorre esse vetor para calcular:

* Soma total dos consumos
* Índice do maior valor
* Índice do menor valor

---

### ▶️ Como Executar o Projeto

### Pré-requisitos:

* Java 17 instalado
* Maven instalado

### Passos:

1. Clone ou extraia o projeto
2. Acesse a pasta do projeto no terminal
3. Execute o comando:

```bash
mvn spring-boot:run
```

4. Acesse no navegador:

```
http://localhost:8080
```

---

### ✅ Conclusão

Este projeto demonstra de forma prática a construção de uma aplicação web simples utilizando Java e Spring Boot, integrando frontend e backend para processamento de dados e exibição de resultados dinâmicos.