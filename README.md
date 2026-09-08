# 🚗 Consulta Tabela Fipe

> Aplicação Java desenvolvida durante o desafio do curso **Java: trabalhando com listas e coleções de dados / consumo de API** da Alura.

O projeto é uma aplicação via linha de comando (Console) que consome a API pública da Tabela Fipe para consultar preços médios de veículos (carros, motos e caminhões) em tempo real, permitindo a filtragem dinâmica por marca, modelo e ano.

---

## 🛠️ Tecnologias e Conceitos Utilizados

* **Java 17+**
* **Spring Boot** (Spring Initializr / CLI)
* **Jackson (com.fasterxml.jackson)**: Desserialização de JSON para objetos Java.
* **HttpClient / HttpRequest / HttpResponse**: Consumo de API REST externa de forma nativa.
* **Manipulação de Streams e Coleções (`java.util.stream`)**: Filtragem e ordenação dinâmica de dados.
* **Records e Interfaces**: Modelagem imutável para mapear a resposta JSON da API.

---

## ⚙️ Como Funciona a Aplicação

1. **Seleção do Tipo de Veículo:** O usuário escolhe entre `Carros`, `Motos` ou `Caminhões`.
2. **Listagem de Marcas:** A aplicação requisita à API e exibe todas as marcas disponíveis para a categoria escolhida.
3. **Seleção de Marca:** O usuário digita o código da marca desejada.
4. **Filtro de Modelos:** É exibida a lista de modelos. O usuário pode digitar um trecho do nome (ex: *"Palio"*, *"Gol"*, *"Civic"*) para filtrar os resultados usando *Streams*.
5. **Histórico de Anos e Preços:** O usuário escolhe um modelo e a aplicação faz buscas assíncronas/iterativas para trazer o valor de todos os anos fabricados daquele modelo.

---

## 📁 Estrutura do Projeto

```text
src/main/java/br/com/alura/tabelafipe/
├── principal/
│   └── Principal.java          # Fluxo do menu de interação via terminal
├── model/
│   ├── Dados.java              # Record genérico para mapear código e nome
│   ├── Modelos.java            # Record para deserializar a lista de modelos
│   └── Veiculo.java            # Record/Classe para os detalhes finais do veículo
├── service/
│   ├── ConsumoApi.java         # Classe responsável pela requisição HTTP
│   ├── ConverteDados.java      # Implementação do Jackson (ObjectMapper)
│   └── IConverteDados.java     # Interface genérica para conversão de DTOs
└── TabelafipeApplication.java  # Classe principal (CommandLineRunner)
```
