package padroescomportamentais.interpreter;

public class ExpressaoValorMaximo implements ExpressaoBicicleta {

    private double valorMaximo;

    public ExpressaoValorMaximo(double valorMaximo) {
        this.valorMaximo = valorMaximo;
    }

    @Override
    public boolean interpretar(Bicicleta bicicleta) {
        return bicicleta.getValor() <= valorMaximo;
    }

    @Override
    public String getDescricao() {
        return "VALOR_MAX:" + valorMaximo;
    }
}
