package br.com.alura.TabelaFipe.modelos;

public class Carro extends Veiculo {
    @Override
    public String toString () {
        return """
                Carro:
                Código da Marca: %d
                Nome da Marca: %s
                Código do Modelo: %d
                Nome do Modelo: %s
                """.formatted(this.getMarca().getCodigo(), this.getMarca().getNome(), this.getModelo().getCodigo(), this.getModelo().getNome());
    }
}
