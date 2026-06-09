package padroescomportamentais.interpreter;

public class ExpressaoModelo implements ExpressaoBicicleta {

    private String modelo;

    public ExpressaoModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public boolean interpretar(Bicicleta bicicleta) {
        return bicicleta.getModelo().toLowerCase().contains(modelo.toLowerCase());
    }

    @Override
    public String getDescricao() {
        return "MODELO:" + modelo;
    }
}
