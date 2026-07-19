package br.com.alura.TabelaFipe.modelos;

public class ModeloMoto extends Modelo {
    public ModeloMoto (DadosModelo modelo) {
        super(modelo);
    }

    @Override
    public String toString () {
        return """
                Moto:
                Código: %d
                Nome do Modelo: %s
                """.formatted(this.codigo, this.nome);
    }
}
