package padroescomportamentais.interpreter;

public class InterpretadorConsultaBicicleta {

    public ExpressaoBicicleta interpretar(String consulta) {
        if (consulta == null || consulta.trim().isEmpty()) {
            throw new IllegalArgumentException("A consulta não pode ser vazia.");
        }

        String consultaNormalizada = consulta.trim();

        String[] partesOu = consultaNormalizada.split("\\s+OU\\s+");
        ExpressaoBicicleta expressao = interpretarTermoE(partesOu[0]);

        for (int i = 1; i < partesOu.length; i++) {
            expressao = new ExpressaoOu(expressao, interpretarTermoE(partesOu[i]));
        }

        return expressao;
    }

    private ExpressaoBicicleta interpretarTermoE(String termo) {
        String[] partesE = termo.trim().split("\\s+E\\s+");
        ExpressaoBicicleta expressao = interpretarFator(partesE[0]);

        for (int i = 1; i < partesE.length; i++) {
            expressao = new ExpressaoE(expressao, interpretarFator(partesE[i]));
        }

        return expressao;
    }

    private ExpressaoBicicleta interpretarFator(String fator) {
        String fatorTratado = fator.trim();

        if (fatorTratado.toUpperCase().startsWith("NAO ")) {
            return new ExpressaoNao(interpretarFator(fatorTratado.substring(4)));
        }

        if (fatorTratado.equalsIgnoreCase("DISPONIVEL")) {
            return new ExpressaoDisponivel();
        }

        String[] partes = fatorTratado.split(":", 2);

        if (partes.length != 2) {
            throw new IllegalArgumentException("Expressão inválida: " + fatorTratado);
        }

        String chave = partes[0].trim().toUpperCase();
        String valor = partes[1].trim();

        if (valor.isEmpty()) {
            throw new IllegalArgumentException("Valor da expressão não pode ser vazio.");
        }

        switch (chave) {
            case "MODELO":
                return new ExpressaoModelo(valor);
            case "TIPO":
                return new ExpressaoTipo(valor);
            case "COR":
                return new ExpressaoCor(valor);
            case "ARO":
                return new ExpressaoAro(Integer.parseInt(valor));
            case "VALOR_MAX":
                return new ExpressaoValorMaximo(Double.parseDouble(valor));
            case "VALOR_MIN":
                return new ExpressaoValorMinimo(Double.parseDouble(valor));
            default:
                throw new IllegalArgumentException("Operador desconhecido: " + chave);
        }
    }
}
