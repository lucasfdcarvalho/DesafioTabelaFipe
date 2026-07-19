package br.com.alura.TabelaFipe.modelos;

public class ModeloCarro extends Modelo {
    public ModeloCarro (DadosModelo modelo) {
        super(modelo);
    }

    @Override
    public String toString () {
        return """
                Carro:
                Código: %d
                Nome do Modelo: %s
                """.formatted(this.codigo, this.nome);
    }
}
