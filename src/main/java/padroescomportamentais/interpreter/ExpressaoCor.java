package padroescomportamentais.interpreter;

public class ExpressaoCor implements ExpressaoBicicleta {

    private String cor;

    public ExpressaoCor(String cor) {
        this.cor = cor;
    }

    @Override
    public boolean interpretar(Bicicleta bicicleta) {
        return bicicleta.getCor().equalsIgnoreCase(cor);
    }

    @Override
    public String getDescricao() {
        return "COR:" + cor;
    }
}
