package br.com.alura.TabelaFipe.modelos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosModelo(Integer codigo, String nome) {
}
