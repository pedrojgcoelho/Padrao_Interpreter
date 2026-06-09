package padroescomportamentais.interpreter;

public class Bicicleta {

    private String modelo;
    private String tipo;
    private String cor;
    private int aro;
    private double valor;
    private boolean disponivel;

    public Bicicleta(String modelo, String tipo, String cor, int aro, double valor, boolean disponivel) {
        this.modelo = modelo;
        this.tipo = tipo;
        this.cor = cor;
        this.aro = aro;
        this.valor = valor;
        this.disponivel = disponivel;
    }

    public String getModelo() {
        return modelo;
    }

    public String getTipo() {
        return tipo;
    }

    public String getCor() {
        return cor;
    }

    public int getAro() {
        return aro;
    }

    public double getValor() {
        return valor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public String getResumo() {
        return modelo + " - " + tipo + " - Cor " + cor
                + " - Aro " + aro + " - R$ " + valor
                + " - " + (disponivel ? "Disponível" : "Indisponível");
    }
}
