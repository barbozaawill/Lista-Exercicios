import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public final class Questao2 {
    private Questao2() {}

    public static void executar() {
        Impressora.cabecalho("Questão 2 — Inserção em Posição Aleatória (" + Configuracao.N_ELEMENTOS_QUADRATICO + " elementos)");
        Impressora.subcabecalho("2.1 — ArrayList vs LinkedList (" + Configuracao.N_TESTES + " testes)");

        inserirEmPosicaoAleatoria(new ArrayList<>());
        inserirEmPosicaoAleatoria(new LinkedList<>());

        ResultadoBenchmark arrayList  = new ResultadoBenchmark(Configuracao.N_TESTES);
        ResultadoBenchmark linkedList = new ResultadoBenchmark(Configuracao.N_TESTES);

        for (int i = 0; i < Configuracao.N_TESTES; i++) {
            arrayList.registrar(Medidor.medir(() -> inserirEmPosicaoAleatoria(new ArrayList<>())));
            linkedList.registrar(Medidor.medir(() -> inserirEmPosicaoAleatoria(new LinkedList<>())));
        }

        Impressora.comparacao("ArrayList", arrayList, "LinkedList", linkedList);
    }

    private static void inserirEmPosicaoAleatoria(List<Integer> lista) {
        Random random = new Random();
        for (int i = 0; i < Configuracao.N_ELEMENTOS_QUADRATICO; i++) {
            int posicao = lista.isEmpty() ? 0 : random.nextInt(lista.size());
            lista.add(posicao, i);
        }
    }
}
