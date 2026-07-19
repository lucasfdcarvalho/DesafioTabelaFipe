package br.com.alura.TabelaFipe.modelos;

public class MarcaCaminhao extends Marca {
    public MarcaCaminhao(DadosMarca marca) {
        super(marca);
    }

    @Override
    public String toString () {
        return """
                Caminhão:
                Código: %d
                Nome da Marca: %s
                """.formatted(this.codigo, this.nome);
    }
}
