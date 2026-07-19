package br.com.alura.TabelaFipe.modelos;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosVeiculo(
        @JsonAlias("Valor")
        String valor,

        @JsonAlias("Marca")
        String marca,

        @JsonAlias("Modelo")
        String modelo,

        @JsonAlias("AnoModelo")
        Integer ano,

        @JsonAlias("Combustivel")
        String combustivel,

        @JsonAlias("CodigoFipe")
        String codigoFipe,

        @JsonAlias("MesReferencia")
        String mesReferencia
) {
    @Override
    public String toString() {
        return """
                Veiculo[valor=%s, marca=%s, modelo=%s, ano=%d, combustivel=%s, codigoFipe=%s, mesReferencia=%s]
                """.formatted(
                valor,
                marca,
                modelo,
                ano,
                combustivel,
                codigoFipe,
                mesReferencia
        ).trim();
    }
}
