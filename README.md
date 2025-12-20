<h1 align="center" style="font-size: 3em">Conversor Moedas</h1>

![foto-de-capa-README.png](foto-de-capa-README.png)

<div align="center">
  <img src="https://img.shields.io/badge/Status-Projeto%20em%20desenvolvimento-yellow" alt="Status do Projeto">
  <img src="https://img.shields.io/badge/Java-17-yellow" alt="Java Version">
  <img src="https://img.shields.io/badge/Gson-2.13-yellow" alt="Gson Version">
  <img src="https://img.shields.io/badge/License-Apache%202.0-yellow" alt="License">
</div>

## Índice
* [Descrição do Projeto](#descrição-do-projeto)
* [Status do Projeto](#status-do-projeto)
* [Funcionalidades e Demonstração da Aplicação](#funcionalidades-e-demonstração-da-aplicação)
* [Acesso ao Projeto](#acesso-ao-projeto)
* [Tecnologias Utilizadas](#tecnologias-utilizadas)
* [Como Executar](#como-executar)
* [Pessoas Desenvolvedoras](#pessoas-desenvolvedoras)
* [Licença](#licença)

## Descrição do Projeto
O **Conversor de Moedas** é uma aplicação console desenvolvida em Java que permite converter valores entre diferentes moedas utilizando taxas de câmbio em tempo real. O projeto consome a API [ExchangeRate-API](https://www.exchangerate-api.com) para obter cotações atualizadas e realizar conversões precisas entre moedas latino-americanas e o dólar americano.

A aplicação foi desenvolvida como parte de um desafio de programação para praticar consumo de APIs REST, manipulação de JSON com Gson e boas práticas de desenvolvimento Java.

## Status do Projeto
🚧 **Em desenvolvimento** - O projeto está em fase de implementação de novas funcionalidades e melhorias.

## Funcionalidades e Demonstração da Aplicação
A aplicação oferece um menu interativo com as seguintes opções de conversão:

- ✅ Dólar (USD) para Real Brasileiro (BRL)
- ✅ Real Brasileiro (BRL) para Dólar (USD)
- ✅ Dólar (USD) para Peso Argentino (ARS)
- ✅ Boliviano (BOB) para Real Brasileiro (BRL)
- ✅ Peso Chileno (CLP) para Real Brasileiro (BRL)
- ✅ Peso Colombiano (COP) para Real Brasileiro (BRL)

### Demonstração

```
=============== Bem-vindo ao Conversor de Moedas ===============

1. Dolár para Real Brasileiro

2. Real Brasileiro para Dolár

3. Dolár para Peso argentino

4. Dinheiro Boliviano para Real Brasileiro

5. Peso chileno para Real Brasileiro

6. Peso colombiano para Real Brasileiro

7. Sair
================================================================
Digite sua opção: 1

Digite o valor que você quer converter de USD para BRL: 100

Valor convertido: 490.50
```


## Acesso ao Projeto
Você pode acessar o código-fonte do projeto através do [repositório no GitHub](https://github.com/ThiagoNascBarros/Challenge-Conversor-Moedas).

### Como Clonar o Repositório
```git clone
https://github.com/ThiagoNascBarros/Challenge-Conversor-Moedas.git
cd Challenge-Conversor-Moedas
```


## Tecnologias Utilizadas
- **Java 17** - Linguagem de programação principal
- **Gson 2.13** - Biblioteca para parsing e manipulação de JSON
- **ExchangeRate-API** - API REST para obtenção de taxas de câmbio em tempo real
- **HttpClient** - Cliente HTTP nativo do Java para requisições REST

## Como Executar

### Pré-requisitos
- Java 17 ou superior instalado
- Chave de API da [ExchangeRate-API](https://www.exchangerate-api.com) (gratuita)

### Passos para Execução
1. Clone o repositório conforme instruções acima
2. Obtenha sua chave de API gratuita em [https://www.exchangerate-api.com](https://www.exchangerate-api.com)
3. Abra o arquivo `src/Main.java` e insira sua chave na variável `KEY`:
```aiignore
final var KEY = "sua-chave-api-aqui";
```
4. Compile e execute o projeto

## Pessoas Desenvolvedoras
| [<img src="https://github.com/ThiagoNascBarros.png" width="115"><br><sub>Thiago Nascimento Barros</sub>](https://github.com/ThiagoNascBarros) |
|:---------------------------------------------------------------------------------------------------------------------------------------------:|

## Licença
Este projeto está sob a licença **Apache License 2.0**. Consulte o arquivo [LICENSE](https://github.com/ThiagoNascBarros/Challenge-Conversor-Moedas/blob/main/LICENSE) para mais detalhes