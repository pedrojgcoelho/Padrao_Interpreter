package padroescomportamentais.interpreter;

public class ExpressaoValorMinimo implements ExpressaoBicicleta {

    private double valorMinimo;

    public ExpressaoValorMinimo(double valorMinimo) {
        this.valorMinimo = valorMinimo;
    }

    @Override
    public boolean interpretar(Bicicleta bicicleta) {
        return bicicleta.getValor() >= valorMinimo;
    }

    @Override
    public String getDescricao() {
        return "VALOR_MIN:" + valorMinimo;
    }
}
