package padroescomportamentais.interpreter;

public class ExpressaoTipo implements ExpressaoBicicleta {

    private String tipo;

    public ExpressaoTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public boolean interpretar(Bicicleta bicicleta) {
        return bicicleta.getTipo().equalsIgnoreCase(tipo);
    }

    @Override
    public String getDescricao() {
        return "TIPO:" + tipo;
    }
}
