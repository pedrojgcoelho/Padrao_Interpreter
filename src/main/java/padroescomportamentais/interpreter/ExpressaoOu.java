package padroescomportamentais.interpreter;

public class ExpressaoOu implements ExpressaoBicicleta {

    private ExpressaoBicicleta esquerda;
    private ExpressaoBicicleta direita;

    public ExpressaoOu(ExpressaoBicicleta esquerda, ExpressaoBicicleta direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public boolean interpretar(Bicicleta bicicleta) {
        return esquerda.interpretar(bicicleta) || direita.interpretar(bicicleta);
    }

    @Override
    public String getDescricao() {
        return "(" + esquerda.getDescricao() + " OU " + direita.getDescricao() + ")";
    }
}
