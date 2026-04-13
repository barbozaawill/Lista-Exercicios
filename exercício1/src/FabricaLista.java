import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public final class FabricaLista {
    private FabricaLista() {}

    public static List<Integer> arrayListPreenchido() {
        return arrayListPreenchido(Configuracao.N_ELEMENTOS);
    }

    public static List<Integer> linkedListPreenchido() {
        return linkedListPreenchido(Configuracao.N_ELEMENTOS);
    }

    public static List<Integer> arrayListPreenchido(int tamanho) {
        List<Integer> lista = new ArrayList<>();
        preencher(lista, tamanho);
        return lista;
    }

    public static List<Integer> linkedListPreenchido(int tamanho) {
        List<Integer> lista = new LinkedList<>();
        preencher(lista, tamanho);
        return lista;
    }

    private static void preencher(List<Integer> lista, int tamanho) {
        for (int i = 0; i < tamanho; i++) lista.add(i);
    }
}
