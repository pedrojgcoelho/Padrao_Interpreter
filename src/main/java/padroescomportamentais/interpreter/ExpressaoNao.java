package padroescomportamentais.interpreter;

public class ExpressaoNao implements ExpressaoBicicleta {

    private ExpressaoBicicleta expressao;

    public ExpressaoNao(ExpressaoBicicleta expressao) {
        this.expressao = expressao;
    }

    @Override
    public boolean interpretar(Bicicleta bicicleta) {
        return !expressao.interpretar(bicicleta);
    }

    @Override
    public String getDescricao() {
        return "NAO " + expressao.getDescricao();
    }
}
