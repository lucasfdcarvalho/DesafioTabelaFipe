package br.com.alura.TabelaFipe.modelos;

public class Modelo {
    protected Integer codigo;
    protected String nome;

    public Modelo(DadosModelo dadosModelo) {
        this.codigo = dadosModelo.codigo();
        this.nome = dadosModelo.nome();
    }

    public Integer getCodigo () {
        return this.codigo;
    }

    public String getNome () {
        return this.nome;
    }
}
