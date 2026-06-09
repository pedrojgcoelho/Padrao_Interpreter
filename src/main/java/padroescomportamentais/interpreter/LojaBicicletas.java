package padroescomportamentais.interpreter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LojaBicicletas {

    private List<Bicicleta> bicicletas;
    private InterpretadorConsultaBicicleta interpretador;

    public LojaBicicletas() {
        this.bicicletas = new ArrayList<>();
        this.interpretador = new InterpretadorConsultaBicicleta();
        carregarEstoqueInicial();
    }

    private void carregarEstoqueInicial() {
        bicicletas.add(new Bicicleta("Mountain Bike Aro 29", "Mountain Bike", "Preta", 29, 2500.00, true));
        bicicletas.add(new Bicicleta("Mountain Bike Trail", "Mountain Bike", "Verde", 29, 3100.00, false));
        bicicletas.add(new Bicicleta("Speed Bike Carbon", "Speed", "Vermelha", 700, 4200.00, true));
        bicicletas.add(new Bicicleta("Bicicleta Urbana", "Urbana", "Azul", 26, 1800.00, true));
        bicicletas.add(new Bicicleta("Gravel Bike Sport", "Gravel", "Preta", 700, 3900.00, true));
    }

    public List<Bicicleta> buscar(String consulta) {
        ExpressaoBicicleta expressao = interpretador.interpretar(consulta);
        List<Bicicleta> resultado = new ArrayList<>();

        for (Bicicleta bicicleta : bicicletas) {
            if (expressao.interpretar(bicicleta)) {
                resultado.add(bicicleta);
            }
        }

        return resultado;
    }

    public String listarResultado(String consulta) {
        List<Bicicleta> resultado = buscar(consulta);

        if (resultado.isEmpty()) {
            return "Nenhuma bicicleta encontrada para a consulta: " + consulta + ".";
        }

        StringBuilder resumo = new StringBuilder();

        for (Bicicleta bicicleta : resultado) {
            if (resumo.length() > 0) {
                resumo.append("\n");
            }

            resumo.append(bicicleta.getResumo());
        }

        return resumo.toString();
    }

    public List<Bicicleta> getBicicletas() {
        return Collections.unmodifiableList(bicicletas);
    }

    public InterpretadorConsultaBicicleta getInterpretador() {
        return interpretador;
    }
}
