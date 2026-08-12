package com.alura.carfipe.principal;

import com.alura.carfipe.model.DadosMarca;
import com.alura.carfipe.model.DadosVeiculos;
import com.alura.carfipe.model.Veiculo;
import com.alura.carfipe.service.ConsumoAPI;
import com.alura.carfipe.service.ConverterDados;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.logging.SocketHandler;
import java.util.stream.Collectors;

public class Principal {
    Scanner leitura = new Scanner(System.in);
    private final String ENDERECO = "https://parallelum.com.br/fipe/api/v1/";
    private ConsumoAPI consumo = new ConsumoAPI();
    private ConverterDados conversor = new ConverterDados();

    public void exibirMenu () {
        System.out.println("""
                ==============================================
                Digite a opcao de veiculo que deseja buscar:
                - Carros
                - Motos
                - Caminhoes
                ==============================================
                """
        );
        var opcaoEscolhida = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + opcaoEscolhida + "/marcas");
        List<DadosMarca> dadosMarca = conversor.obterLista(json, DadosMarca.class);
        dadosMarca.stream().sorted(Comparator.comparing(DadosMarca::codigo)).forEach(System.out::println);

        System.out.println("Digite o numero da marca do seu veiculo: ");
        var marcaEscolhida = leitura.nextLine();
        json = consumo.obterDados(ENDERECO + opcaoEscolhida + "/marcas/" + marcaEscolhida + "/modelos");
        var modelosMarca = conversor.obterDados(json, DadosVeiculos.class);
        System.out.println("Veiculos da marca " + marcaEscolhida);
        modelosMarca.modelos().stream().sorted(Comparator.comparing(DadosMarca::codigo)).forEach(System.out::println);

        System.out.println("Digite um trecho do nome do seu veiculo:");
        var modeloVeiculo = leitura.nextLine();
        List<DadosMarca> veiculosFiltrados = modelosMarca.modelos().stream()
                .filter(m -> m.nome().toLowerCase().contains(modeloVeiculo.toLowerCase())).collect(Collectors.toList());

        System.out.println("Modelos Filtrados: ");
        veiculosFiltrados.forEach(System.out::println);

        System.out.println("Digite por favor o codigo do veiculo: ");
        var codigoVeiculo = leitura.nextLine();
        var enderecoModelos = ENDERECO + opcaoEscolhida + "/marcas/" + marcaEscolhida + "/modelos/" + codigoVeiculo + "/anos";
        json = consumo.obterDados(enderecoModelos);
        List <DadosMarca> anos = conversor.obterLista(json, DadosMarca.class);
        List < Veiculo> veiculos = new ArrayList<>();
        for (int i = 0; i < anos.size(); i++) {
            var enderecoAnos = enderecoModelos + "/" + anos.get(i).codigo();
            json = consumo.obterDados(enderecoAnos);
            Veiculo veiculo = conversor.obterDados(json, Veiculo.class);
            veiculos.add(veiculo);
        }

        System.out.println("Veiculos encontrados: ");
        veiculos.forEach(System.out::println);

    }
}
