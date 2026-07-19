package br.com.alura.TabelaFipe.modelos;

public class MarcaMoto extends Marca {
    public MarcaMoto(DadosMarca marca) {
        super(marca);
    }

    @Override
    public String toString () {
        return """
                Moto:
                Código: %d
                Nome da Marca: %s
                """.formatted(this.codigo, this.nome);
    }
}
