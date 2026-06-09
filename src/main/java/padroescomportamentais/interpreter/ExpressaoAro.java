package padroescomportamentais.interpreter;

public class ExpressaoAro implements ExpressaoBicicleta {

    private int aro;

    public ExpressaoAro(int aro) {
        this.aro = aro;
    }

    @Override
    public boolean interpretar(Bicicleta bicicleta) {
        return bicicleta.getAro() == aro;
    }

    @Override
    public String getDescricao() {
        return "ARO:" + aro;
    }
}
