package br.com.alura.TabelaFipe.modelos;

public class Moto extends Veiculo {
    @Override
    public String toString () {
        return """
                Moto:
                Código da Marca: %d
                Nome da Marca: %s
                Código do Modelo: %d
                Nome do Modelo: %s
                """.formatted(this.getMarca().getCodigo(), this.getMarca().getNome(), this.getModelo().getCodigo(), this.getModelo().getNome());
    }
}
