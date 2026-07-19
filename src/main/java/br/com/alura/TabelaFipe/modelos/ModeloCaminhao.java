package br.com.alura.TabelaFipe.modelos;

public class ModeloCaminhao extends Modelo {
    public ModeloCaminhao (DadosModelo modelo) {
        super(modelo);
    }

    @Override
    public String toString () {
        return """
                Caminhão:
                Código: %d
                Nome do Modelo: %s
                """.formatted(this.codigo, this.nome);
    }
}
