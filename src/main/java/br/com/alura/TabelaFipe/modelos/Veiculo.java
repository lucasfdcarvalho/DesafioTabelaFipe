package br.com.alura.TabelaFipe.modelos;

public class Veiculo {
    protected Marca marca;
    protected Modelo modelo;

    public Marca getMarca() {
        return marca;
    }

    public Modelo getModelo() {
        return modelo;
    }

    public void adicionarMarca (Marca marca) {
        this.marca = marca;
    }

    public void adicionarModelo (Modelo modelo) {
        this.modelo = modelo;
    }
}
