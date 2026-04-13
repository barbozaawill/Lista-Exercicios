import java.util.List;
import java.util.Random;

public final class Questao5 {
    private Questao5() {}

    public static void executar() {
        Impressora.cabecalho("Questão 5 — Acesso Aleatório ("
                + Configuracao.N_ACESSOS + " acessos, " + Configuracao.N_ELEMENTOS + " elementos)");
        Impressora.subcabecalho("5.1 — ArrayList vs LinkedList (" + Configuracao.N_TESTES + " testes)");

        List<Integer> arrayListFixo  = FabricaLista.arrayListPreenchido();
        List<Integer> linkedListFixo = FabricaLista.linkedListPreenchido();

        acessarAleatorio(arrayListFixo);
        acessarAleatorio(linkedListFixo);

        ResultadoBenchmark arrayList  = new ResultadoBenchmark(Configuracao.N_TESTES);
        ResultadoBenchmark linkedList = new ResultadoBenchmark(Configuracao.N_TESTES);

        for (int i = 0; i < Configuracao.N_TESTES; i++) {
            arrayList.registrar(Medidor.medir(() -> acessarAleatorio(arrayListFixo)));
            linkedList.registrar(Medidor.medir(() -> acessarAleatorio(linkedListFixo)));
        }

        Impressora.comparacao("ArrayList", arrayList, "LinkedList", linkedList);
    }

    private static void acessarAleatorio(List<Integer> lista) {
        Random random = new Random();
        for (int i = 0; i < Configuracao.N_ACESSOS; i++) lista.get(random.nextInt(lista.size()));
    }
}
