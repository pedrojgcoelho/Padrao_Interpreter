package padroescomportamentais.interpreter;

public class LojaBicicletasInterpreterDemo {

    public static void main(String[] args) {
        LojaBicicletas loja = new LojaBicicletas();

        System.out.println("Consulta 1:");
        System.out.println(loja.listarResultado("TIPO:Mountain Bike E DISPONIVEL"));

        System.out.println();
        System.out.println("Consulta 2:");
        System.out.println(loja.listarResultado("COR:Preta E VALOR_MAX:3000"));

        System.out.println();
        System.out.println("Consulta 3:");
        System.out.println(loja.listarResultado("TIPO:Speed OU TIPO:Gravel"));

        System.out.println();
        System.out.println("Consulta 4:");
        System.out.println(loja.listarResultado("NAO DISPONIVEL"));
    }
}
