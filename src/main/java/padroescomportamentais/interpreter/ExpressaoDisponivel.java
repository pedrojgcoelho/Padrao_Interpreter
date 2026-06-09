package padroescomportamentais.interpreter;

public class ExpressaoDisponivel implements ExpressaoBicicleta {

    @Override
    public boolean interpretar(Bicicleta bicicleta) {
        return bicicleta.isDisponivel();
    }

    @Override
    public String getDescricao() {
        return "DISPONIVEL";
    }
}
