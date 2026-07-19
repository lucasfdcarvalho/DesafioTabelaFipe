package br.com.alura.TabelaFipe.modelos;

public class Marca {
    protected Integer codigo;
    protected String nome;

    public Marca(DadosMarca dadosMarca) {
        this.codigo = dadosMarca.codigo();
        this.nome = dadosMarca.nome();
    }

    public Integer getCodigo () {
        return this.codigo;
    }

    public String getNome () {
        return this.nome;
    }
}
