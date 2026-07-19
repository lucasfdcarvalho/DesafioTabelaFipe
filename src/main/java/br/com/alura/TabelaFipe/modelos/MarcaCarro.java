package br.com.alura.TabelaFipe.modelos;

public class MarcaCarro extends Marca{
    public MarcaCarro(DadosMarca marca) {
        super(marca);
    }

    @Override
    public String toString () {
        return """
                Carro:
                Código: %d
                Nome da Marca: %s
                """.formatted(this.codigo, this.nome);
    }
}
