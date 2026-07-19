package br.com.alura.TabelaFipe.principal;

import br.com.alura.TabelaFipe.modelos.*;
import br.com.alura.TabelaFipe.service.ConsumoAPI;
import br.com.alura.TabelaFipe.service.Conversor;

import java.util.*;

public class Principal {
    public void exibeMenu () {
        Veiculo veiculoModel;

        Scanner leitor = new Scanner(System.in);
        Conversor conversor = new Conversor();

        String apiURL = "https://parallelum.com.br/fipe/api/v1/%s/marcas";

        System.out.println("""
        **** OPÇÕES ****
        Carros
        Motos
        Caminhões
        """);

        System.out.println("Digite uma das opções para consultar valores:");
        String veiculo = leitor.nextLine().trim().toLowerCase();

        String endpoint;

        switch (veiculo) {
            case "carros":
                veiculoModel = new Carro();
                endpoint = "carros";
                break;

            case "motos":
                veiculoModel = new Moto();
                endpoint = "motos";
                break;

            case "caminhões":
            case "caminhoes":
                veiculoModel = new Caminhao();
                endpoint = "caminhoes";
                break;

            default:
                throw new IllegalArgumentException(
                        "Opção inválida. Escolha carros, motos ou caminhões."
                );
        }

        String apiURLMarca = apiURL.formatted(endpoint);

        String json = ConsumoAPI.obterDados(apiURLMarca);

        List<DadosMarca> dadosMarcasList =
                conversor.converterDados(json, DadosMarca.class);

        List<Marca> marcas = new ArrayList<>();

        dadosMarcasList.forEach(m -> {
            switch (endpoint) {
                case "carros" -> marcas.add(new MarcaCarro(m));
                case "motos" -> marcas.add(new MarcaMoto(m));
                case "caminhoes" -> marcas.add(new MarcaCaminhao(m));
            }
        });

        marcas.stream()
                .sorted(Comparator.comparing(Marca::getCodigo))
                .forEach(System.out::println);

        System.out.println("Informe o código da marca para consulta:");
        Integer codigo = leitor.nextInt();

        Marca marcaSelecionada = marcas.stream()
                .filter(m -> Objects.equals(m.getCodigo(), codigo))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Não foi encontrada uma marca com o código " + codigo
                        )
                );

        veiculoModel.adicionarMarca(marcaSelecionada);

        String apiURLModelo = apiURLMarca + "/" + codigo + "/modelos";

        json = ConsumoAPI.obterDados(apiURLModelo);

        List<DadosModelo> dadosModeloList = conversor.converterDadosModelos(json, DadosModelo.class);

        List<Modelo> modelos = new ArrayList<>();

        dadosModeloList.forEach(m -> {
            if (veiculo.equalsIgnoreCase("carros")) {
                ModeloCarro modeloCarro = new ModeloCarro(m);
                modelos.add(modeloCarro);
            } else if (veiculo.equalsIgnoreCase("motos")) {
                ModeloMoto modeloMoto = new ModeloMoto(m);
                modelos.add(modeloMoto);
            } else if (veiculo.equalsIgnoreCase("caminhões") || veiculo.equalsIgnoreCase("caminhoes")) {
                ModeloCaminhao modeloCaminhao = new ModeloCaminhao(m);
                modelos.add(modeloCaminhao);
            }
        });

        modelos.stream()
                .sorted(Comparator.comparing(Modelo::getCodigo))
                .forEach(System.out::println);

        System.out.println("Digite o código do modelo para consultar valores:");
        Integer codigoModelo = leitor.nextInt();

        Modelo modeloSelecionado = modelos.stream()
                .filter(m -> Objects.equals(m.getCodigo(), codigoModelo))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Não foi encontrado um modelo com o código " + codigoModelo
                        )
                );

        veiculoModel.adicionarModelo(modeloSelecionado);

        String apiURLAnoModelo = apiURLModelo + "/" + codigoModelo + "/anos";

        json = ConsumoAPI.obterDados(apiURLAnoModelo);

        List<DadosAno> dadosAnoList = conversor.converterDados(json, DadosAno.class);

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


        System.out.println("\nTodos os veículos com os valores por ano:");

        veiculosPorAno.forEach(System.out::println);

    }
}
