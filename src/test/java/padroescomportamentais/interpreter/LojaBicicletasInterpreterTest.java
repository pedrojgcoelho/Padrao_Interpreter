package padroescomportamentais.interpreter;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class LojaBicicletasInterpreterTest {

    @Test
    public void deveInterpretarConsultaPorTipoEDisponibilidade() {
        LojaBicicletas loja = new LojaBicicletas();

        List<Bicicleta> resultado = loja.buscar("TIPO:Mountain Bike E DISPONIVEL");

        assertEquals(1, resultado.size());
        assertEquals("Mountain Bike Aro 29", resultado.get(0).getModelo());
    }

    @Test
    public void deveInterpretarConsultaPorCorEValorMaximo() {
        LojaBicicletas loja = new LojaBicicletas();

        List<Bicicleta> resultado = loja.buscar("COR:Preta E VALOR_MAX:3000");

        assertEquals(1, resultado.size());
        assertEquals("Mountain Bike Aro 29", resultado.get(0).getModelo());
    }

    @Test
    public void deveInterpretarConsultaComOu() {
        LojaBicicletas loja = new LojaBicicletas();

        List<Bicicleta> resultado = loja.buscar("TIPO:Speed OU TIPO:Gravel");

        assertEquals(2, resultado.size());
        assertEquals("Speed Bike Carbon", resultado.get(0).getModelo());
        assertEquals("Gravel Bike Sport", resultado.get(1).getModelo());
    }

    @Test
    public void deveInterpretarConsultaComNao() {
        LojaBicicletas loja = new LojaBicicletas();

        List<Bicicleta> resultado = loja.buscar("NAO DISPONIVEL");

        assertEquals(1, resultado.size());
        assertEquals("Mountain Bike Trail", resultado.get(0).getModelo());
    }

    @Test
    public void deveInterpretarConsultaPorAro() {
        LojaBicicletas loja = new LojaBicicletas();

        List<Bicicleta> resultado = loja.buscar("ARO:26");

        assertEquals(1, resultado.size());
        assertEquals("Bicicleta Urbana", resultado.get(0).getModelo());
    }

    @Test
    public void deveInterpretarConsultaPorModeloParcial() {
        LojaBicicletas loja = new LojaBicicletas();

        List<Bicicleta> resultado = loja.buscar("MODELO:Carbon");

        assertEquals(1, resultado.size());
        assertEquals("Speed Bike Carbon", resultado.get(0).getModelo());
    }

    @Test
    public void deveRetornarNenhumaBicicletaQuandoConsultaNaoEncontrarResultado() {
        LojaBicicletas loja = new LojaBicicletas();

        assertEquals(
                "Nenhuma bicicleta encontrada para a consulta: TIPO:Infantil.",
                loja.listarResultado("TIPO:Infantil")
        );
    }

    @Test
    public void deveRetornarErroParaConsultaVazia() {
        InterpretadorConsultaBicicleta interpretador = new InterpretadorConsultaBicicleta();

        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar(""));
    }

    @Test
    public void deveRetornarErroParaOperadorDesconhecido() {
        InterpretadorConsultaBicicleta interpretador = new InterpretadorConsultaBicicleta();

        assertThrows(IllegalArgumentException.class, () -> interpretador.interpretar("MARCA:Trek"));
    }

    @Test
    public void deveMontarDescricaoDaExpressaoInterpretada() {
        InterpretadorConsultaBicicleta interpretador = new InterpretadorConsultaBicicleta();

        ExpressaoBicicleta expressao = interpretador.interpretar("TIPO:Mountain Bike E DISPONIVEL");

        assertEquals("(TIPO:Mountain Bike E DISPONIVEL)", expressao.getDescricao());
    }
}
