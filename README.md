# Consulta Tabela FIPE

Aplicação de console desenvolvida em Java para consultar informações e valores de carros, motos e caminhões por meio de uma API da Tabela FIPE.

O usuário escolhe o tipo de veículo, seleciona uma marca e informa o código de um modelo. A aplicação consulta todos os anos disponíveis para esse modelo e apresenta os valores correspondentes a cada ano.

---

## Sobre o projeto

Este projeto foi desenvolvido como desafio prático para conclusão do curso **Java: trabalhando com lambdas, streams e Spring Framework**, da plataforma [Alura](https://www.alura.com.br/).

O principal objetivo do desafio foi aplicar, na prática, conhecimentos relacionados a:

- Consumo de APIs REST;
- Conversão de dados JSON para objetos Java;
- Expressões lambda;
- Stream API;
- Collections;
- Records;
- Programação Orientada a Objetos;
- Spring Boot.

Além dos conteúdos propostos no curso, o projeto foi organizado com classes específicas para carros, motos e caminhões, utilizando conceitos como herança, encapsulamento, polimorfismo e separação de responsabilidades.

---

## Funcionalidades

A aplicação permite:

- Escolher entre carros, motos e caminhões;
- Consultar as marcas disponíveis para a categoria escolhida;
- Ordenar as marcas pelo código;
- Selecionar uma marca por meio do seu código;
- Consultar os modelos pertencentes à marca selecionada;
- Ordenar os modelos pelo código;
- Selecionar um modelo;
- Consultar todos os anos disponíveis para o modelo escolhido;
- Realizar uma consulta individual para cada ano encontrado;
- Ordenar os resultados do ano mais recente para o mais antigo;
- Exibir o valor e as demais informações do veículo em cada ano.

As informações apresentadas incluem:

- Valor do veículo;
- Marca;
- Modelo;
- Ano;
- Combustível;
- Código FIPE;
- Mês de referência.

---

## Fluxo da aplicação

O processo de consulta acontece da seguinte forma:

```text
Escolha do tipo de veículo
             ↓
Consulta das marcas
             ↓
Seleção da marca pelo código
             ↓
Consulta dos modelos
             ↓
Seleção do modelo pelo código
             ↓
Consulta de todos os anos disponíveis
             ↓
Consulta das informações de cada ano
             ↓
Ordenação e exibição dos resultados
```

Após o usuário informar o código de um modelo, a aplicação consulta os anos disponíveis e utiliza cada código de ano para realizar uma nova requisição.

Exemplo:

```text
/modelos/5940/anos/2014-3
/modelos/5940/anos/2015-3
/modelos/5940/anos/2016-3
```

Cada resposta é convertida em um objeto Java e adicionada a uma lista, que posteriormente é ordenada do ano mais recente para o mais antigo.

---

## Exemplo de execução

```text
**** OPÇÕES ****
Carros
Motos
Caminhões

Digite uma das opções para consultar valores:
carros

Informe o código da marca para consulta:
21

Digite o código do modelo para consultar valores:
545

Todos os veículos com os valores por ano:

Veiculo[valor=R$ 15.872,00, marca=Fiat, modelo=Palio Weekend Adventure 1.6 8V/16V, ano=2003, combustivel=Gasolina, codigoFipe=001123-4, mesReferencia=julho de 2026]

Veiculo[valor=R$ 14.403,00, marca=Fiat, modelo=Palio Weekend Adventure 1.6 8V/16V, ano=2002, combustivel=Gasolina, codigoFipe=001123-4, mesReferencia=julho de 2026]

Veiculo[valor=R$ 13.435,00, marca=Fiat, modelo=Palio Weekend Adventure 1.6 8V/16V, ano=2001, combustivel=Gasolina, codigoFipe=001123-4, mesReferencia=julho de 2026]
```

> Os valores e o mês de referência podem variar de acordo com os dados disponibilizados pela API no momento da consulta.

---

## Tecnologias utilizadas

- Java 25;
- Spring Boot 4.1.0;
- Spring Framework;
- Maven;
- Jackson Databind;
- Java HTTP Client;
- API REST;
- Expressões Lambda;
- Stream API;
- Records.

---

## Conceitos praticados

Durante o desenvolvimento do projeto, foram aplicados os seguintes conceitos:

- Programação Orientada a Objetos;
- Herança;
- Polimorfismo;
- Encapsulamento;
- Classes e objetos;
- Records;
- Collections;
- Listas genéricas;
- Métodos genéricos;
- Expressões lambda;
- Stream API;
- Consumo de APIs REST;
- Requisições HTTP;
- Manipulação de respostas JSON;
- Conversão de JSON para objetos Java;
- Tratamento de exceções;
- Separação de responsabilidades;
- Execução de aplicações de console com `CommandLineRunner`.

Entre as principais operações da Stream API utilizadas estão:

- `map`;
- `filter`;
- `sorted`;
- `forEach`;
- `findFirst`;
- `toList`.

---

## API utilizada

O projeto utiliza uma API pública para consultar os dados da Tabela FIPE.

### URL base

```text
https://parallelum.com.br/fipe/api/v1/
```

### Documentação

A documentação da API está disponível em:

[Documentação da API FIPE](https://deividfortuna.github.io/fipe/)

### Exemplos de endpoints

#### Consulta das marcas de carros

```text
https://parallelum.com.br/fipe/api/v1/carros/marcas
```

#### Consulta dos modelos de uma marca

```text
https://parallelum.com.br/fipe/api/v1/carros/marcas/59/modelos
```

#### Consulta dos anos disponíveis para um modelo

```text
https://parallelum.com.br/fipe/api/v1/carros/marcas/59/modelos/5940/anos
```

#### Consulta das informações de um veículo em determinado ano

```text
https://parallelum.com.br/fipe/api/v1/carros/marcas/59/modelos/5940/anos/2014-3
```

---

## Estrutura do projeto

```text
src
├── main
│   ├── java
│   │   └── br
│   │       └── com
│   │           └── alura
│   │               └── TabelaFipe
│   │                   ├── modelos
│   │                   │   ├── Veiculo.java
│   │                   │   ├── Carro.java
│   │                   │   ├── Moto.java
│   │                   │   ├── Caminhao.java
│   │                   │   ├── Marca.java
│   │                   │   ├── MarcaCarro.java
│   │                   │   ├── MarcaMoto.java
│   │                   │   ├── MarcaCaminhao.java
│   │                   │   ├── Modelo.java
│   │                   │   ├── ModeloCarro.java
│   │                   │   ├── ModeloMoto.java
│   │                   │   ├── ModeloCaminhao.java
│   │                   │   ├── AnoModelo.java
│   │                   │   ├── DadosMarca.java
│   │                   │   ├── DadosModelo.java
│   │                   │   ├── DadosAno.java
│   │                   │   └── DadosVeiculo.java
│   │                   │
│   │                   ├── principal
│   │                   │   └── Principal.java
│   │                   │
│   │                   ├── service
│   │                   │   ├── ConsumoAPI.java
│   │                   │   └── Conversor.java
│   │                   │
│   │                   └── TabelaFipeApplication.java
│   │
│   └── resources
│       └── application.properties
│
└── test
    └── java
```

### Responsabilidades principais

- `Principal`: controla o menu, as escolhas do usuário e o fluxo das consultas;
- `ConsumoAPI`: realiza as requisições HTTP;
- `Conversor`: converte os dados JSON para listas e objetos Java;
- `DadosMarca`, `DadosModelo`, `DadosAno` e `DadosVeiculo`: representam os dados retornados pela API;
- `Veiculo`, `Marca` e `Modelo`: representam as entidades principais do sistema;
- `Carro`, `Moto` e `Caminhao`: especializam os diferentes tipos de veículo.

---

## Conversão dos dados

A aplicação utiliza a biblioteca Jackson para converter as respostas JSON da API em objetos Java.

O projeto possui métodos genéricos para converter:

- Uma lista JSON;
- A lista de modelos localizada dentro da propriedade `modelos`;
- Um único objeto JSON com as informações completas do veículo.

Exemplo de conversão genérica:

```java
public <T> List<T> converterDados(String json, Class<T> classe) {
    try {
        JavaType tipoLista = mapper.getTypeFactory()
                .constructCollectionType(List.class, classe);

        return mapper.readValue(json, tipoLista);
    } catch (JsonProcessingException e) {
        throw new RuntimeException(e);
    }
}
```

---

## Consulta dos valores por ano

Depois de obter a lista de anos disponíveis para um modelo, a aplicação utiliza `map` para transformar cada ano em um objeto com as informações completas do veículo:

```java
List<DadosVeiculo> veiculosPorAno = dadosAnoList.stream()
        .map(ano -> {
            String apiURLValor =
                    apiURLAnoModelo + "/" + ano.codigo();

            String jsonVeiculo =
                    ConsumoAPI.obterDados(apiURLValor);

            return conversor.converterObjeto(
                    jsonVeiculo,
                    DadosVeiculo.class
            );
        })
        .sorted(
                Comparator.comparing(DadosVeiculo::ano)
                        .reversed()
        )
        .toList();
```

Dessa forma, o usuário precisa informar somente o código do modelo. A aplicação consulta automaticamente os valores de todos os anos disponíveis.

---

## Como executar o projeto

### Pré-requisitos

Para executar o projeto, é necessário ter instalado:

- Java 25 ou uma versão compatível com o projeto;
- Git.

O projeto possui o Maven Wrapper, portanto não é obrigatório ter o Maven instalado separadamente.

### Clonando o repositório

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
```

Acesse a pasta do projeto:

```bash
cd TabelaFipe
```

### Executando no Windows

```bash
mvnw.cmd spring-boot:run
```

### Executando no Linux ou macOS

```bash
./mvnw spring-boot:run
```

Também é possível abrir o projeto em uma IDE, como IntelliJ IDEA ou Eclipse, e executar a classe:

```text
TabelaFipeApplication
```

> É necessário estar conectado à internet durante a execução, pois os dados são consultados em uma API externa.

---

## Aprendizados

O desenvolvimento deste projeto permitiu aprofundar meus conhecimentos em consumo de APIs externas e conversão de respostas JSON para objetos Java.

Também pratiquei o uso de expressões lambda e da Stream API para localizar, filtrar, transformar, ordenar e exibir dados.

Outro aprendizado importante foi a criação de métodos genéricos para trabalhar com diferentes formatos de resposta JSON, além da organização do projeto em classes com responsabilidades específicas.

---

## Possíveis melhorias

Algumas melhorias que poderão ser implementadas futuramente:

- Permitir novas consultas sem reiniciar a aplicação;
- Adicionar uma opção para retornar ao menu anterior;
- Permitir a busca de marcas e modelos pelo nome;
- Melhorar a validação das informações digitadas;
- Tratar erros de conexão e respostas inválidas da API;
- Criar exceções personalizadas;
- Adicionar testes unitários;
- Adicionar logs para acompanhar as requisições;
- Implementar cache para evitar consultas repetidas;
- Criar uma interface gráfica ou aplicação web.

---

## Autor

Desenvolvido por **Lucas Freitas de Carvalho**.

Projeto criado para fins de estudo e prática durante a formação em Java da plataforma Alura.