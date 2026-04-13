import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public final class Questao1 {
    private Questao1() {}

    public static void executar() {
        Impressora.cabecalho("Questão 1 — Inserção no Final (" + Configuracao.N_ELEMENTOS + " elementos)");
        compararInsercaoFinal();
        compararCapacidadesIniciais();
    }

    private static void compararInsercaoFinal() {
        Impressora.subcabecalho("1.1 — ArrayList vs LinkedList (" + Configuracao.N_TESTES + " testes)");

        inserirNoFinal(new ArrayList<>());
        inserirNoFinal(new LinkedList<>());

        ResultadoBenchmark arrayList  = new ResultadoBenchmark(Configuracao.N_TESTES);
        ResultadoBenchmark linkedList = new ResultadoBenchmark(Configuracao.N_TESTES);

        for (int i = 0; i < Configuracao.N_TESTES; i++) {
            arrayList.registrar(Medidor.medir(() -> inserirNoFinal(new ArrayList<>())));
            linkedList.registrar(Medidor.medir(() -> inserirNoFinal(new LinkedList<>())));
        }

        Impressora.comparacao("ArrayList", arrayList, "LinkedList", linkedList);
    }

    private static void compararCapacidadesIniciais() {
        Impressora.subcabecalho("1.2 — Capacidade Inicial do ArrayList (" + Configuracao.N_TESTES_CAP + " testes cada)");

        ResultadoBenchmark[] resultados = new ResultadoBenchmark[Configuracao.CAPACIDADES.length];

        for (int idx = 0; idx < Configuracao.CAPACIDADES.length; idx++) {
            int capacidade = Configuracao.CAPACIDADES[idx];
            resultados[idx] = new ResultadoBenchmark(Configuracao.N_TESTES_CAP);
            inserirNoFinal(new ArrayList<>(capacidade));
            for (int i = 0; i < Configuracao.N_TESTES_CAP; i++) {
                resultados[idx].registrar(Medidor.medir(() -> inserirNoFinal(new ArrayList<>(capacidade))));
            }
            Impressora.resultadoCapacidade(capacidade, resultados[idx].mediaMs());
        }

        Impressora.melhorCapacidade(Configuracao.CAPACIDADES, resultados);
    }

    private static void inserirNoFinal(List<Integer> lista) {
        for (int i = 0; i < Configuracao.N_ELEMENTOS; i++) lista.add(i);
    }
}
