import java.util.List;
import java.util.Random;

public final class Questao4 {
    private Questao4() {}

    public static void executar() {
        Impressora.cabecalho("Questão 4 — Remoção em Índice Aleatório (" + Configuracao.N_ELEMENTOS_QUADRATICO + " elementos)");
        Impressora.subcabecalho("4.1 — ArrayList vs LinkedList (" + Configuracao.N_TESTES + " testes)");

        removerEmIndiceAleatorio(FabricaLista.arrayListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO));
        removerEmIndiceAleatorio(FabricaLista.linkedListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO));

        ResultadoBenchmark arrayList  = new ResultadoBenchmark(Configuracao.N_TESTES);
        ResultadoBenchmark linkedList = new ResultadoBenchmark(Configuracao.N_TESTES);

        for (int i = 0; i < Configuracao.N_TESTES; i++) {
            List<Integer> al = FabricaLista.arrayListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO);
            List<Integer> ll = FabricaLista.linkedListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO);
            arrayList.registrar(Medidor.medir(() -> removerEmIndiceAleatorio(al)));
            linkedList.registrar(Medidor.medir(() -> removerEmIndiceAleatorio(ll)));
        }

        Impressora.comparacao("ArrayList", arrayList, "LinkedList", linkedList);
    }

    private static void removerEmIndiceAleatorio(List<Integer> lista) {
        Random random = new Random();
        while (!lista.isEmpty()) lista.remove(random.nextInt(lista.size()));
    }
}
