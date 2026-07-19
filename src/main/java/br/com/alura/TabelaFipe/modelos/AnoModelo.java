package br.com.alura.TabelaFipe.modelos;

public class AnoModelo {
    protected String codigo;
    protected String nome;

    public AnoModelo(DadosAno dadosAno) {
        this.codigo = dadosAno.codigo();
        this.nome = dadosAno.nome();
    }

    public String getCodigo () {
        return this.codigo;
    }

    public String getNome () {
        return this.nome;
    }

    @Override
    public String toString() {
        return "Código: %s | Ano: %s".formatted(codigo, nome);
    }
}
