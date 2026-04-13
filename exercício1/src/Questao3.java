import java.util.List;

public final class Questao3 {
    private Questao3() {}

    public static void executar() {
        Impressora.cabecalho("Questão 3 — Remoção de Elementos (" + Configuracao.N_ELEMENTOS_QUADRATICO + " elementos)");
        compararRemocaoPrimeiro();
        compararRemocaoUltimo();
    }

    private static void compararRemocaoPrimeiro() {
        Impressora.subcabecalho("3.1 — Remoção do Primeiro Elemento (" + Configuracao.N_TESTES + " testes)");

        removerPrimeiro(FabricaLista.arrayListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO));
        removerPrimeiro(FabricaLista.linkedListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO));

        ResultadoBenchmark arrayList  = new ResultadoBenchmark(Configuracao.N_TESTES);
        ResultadoBenchmark linkedList = new ResultadoBenchmark(Configuracao.N_TESTES);

        for (int i = 0; i < Configuracao.N_TESTES; i++) {
            List<Integer> al = FabricaLista.arrayListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO);
            List<Integer> ll = FabricaLista.linkedListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO);
            arrayList.registrar(Medidor.medir(() -> removerPrimeiro(al)));
            linkedList.registrar(Medidor.medir(() -> removerPrimeiro(ll)));
        }

        Impressora.comparacao("ArrayList", arrayList, "LinkedList", linkedList);
    }

    private static void compararRemocaoUltimo() {
        Impressora.subcabecalho("3.2 — Remoção do Último Elemento (" + Configuracao.N_TESTES + " testes)");

        removerUltimo(FabricaLista.arrayListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO));
        removerUltimo(FabricaLista.linkedListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO));

        ResultadoBenchmark arrayList  = new ResultadoBenchmark(Configuracao.N_TESTES);
        ResultadoBenchmark linkedList = new ResultadoBenchmark(Configuracao.N_TESTES);

        for (int i = 0; i < Configuracao.N_TESTES; i++) {
            List<Integer> al = FabricaLista.arrayListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO);
            List<Integer> ll = FabricaLista.linkedListPreenchido(Configuracao.N_ELEMENTOS_QUADRATICO);
            arrayList.registrar(Medidor.medir(() -> removerUltimo(al)));
            linkedList.registrar(Medidor.medir(() -> removerUltimo(ll)));
        }

        Impressora.comparacao("ArrayList", arrayList, "LinkedList", linkedList);
    }

    private static void removerPrimeiro(List<Integer> lista) {
        while (!lista.isEmpty()) lista.remove(0);
    }

    private static void removerUltimo(List<Integer> lista) {
        while (!lista.isEmpty()) lista.remove(lista.size() - 1);
    }
}
