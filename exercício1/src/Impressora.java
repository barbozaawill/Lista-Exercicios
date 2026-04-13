public final class Impressora {
    private static final String LINHA_DUPLA   = "=".repeat(64);
    private static final String LINHA_SIMPLES = "-".repeat(64);
    private Impressora() {}

    public static void cabecalho(String titulo) {
        System.out.println();
        System.out.println(LINHA_DUPLA);
        System.out.println("  " + titulo);
        System.out.println(LINHA_DUPLA);
    }

    public static void subcabecalho(String titulo) {
        System.out.println(LINHA_SIMPLES);
        System.out.println("  " + titulo);
        System.out.println(LINHA_SIMPLES);
    }

    public static void comparacao(String nomeA, ResultadoBenchmark a,
                                   String nomeB, ResultadoBenchmark b) {
        System.out.printf("  %-12s → média: %10.4f ms%n", nomeA, a.mediaMs());
        System.out.printf("  %-12s → média: %10.4f ms%n", nomeB, b.mediaMs());
        System.out.println();
        imprimirVencedor(nomeA, a.mediaMs(), nomeB, b.mediaMs());
        System.out.println();
    }

    public static void resultadoCapacidade(int capacidade, double mediaMs) {
        System.out.printf("  Capacidade %7d → média: %10.4f ms%n", capacidade, mediaMs);
    }

    public static void melhorCapacidade(int[] capacidades, ResultadoBenchmark[] resultados) {
        double melhorMedia = Double.MAX_VALUE;
        double piorMedia   = 0.0;
        int    melhorCap   = 0;

        for (int i = 0; i < resultados.length; i++) {
            double media = resultados[i].mediaMs();
            if (media < melhorMedia) { melhorMedia = media; melhorCap = capacidades[i]; }
            if (media > piorMedia)   { piorMedia   = media; }
        }

        System.out.printf("%n  Mais rápida: capacidade %d (%.2fx mais rápida que a mais lenta)%n",
                melhorCap, piorMedia / melhorMedia);
        System.out.println();
    }

    private static void imprimirVencedor(String nomeA, double mediaA,
                                          String nomeB, double mediaB) {
        String vencedor;
        double razao;
        if (mediaA <= mediaB) { vencedor = nomeA; razao = mediaB / mediaA; }
        else                  { vencedor = nomeB; razao = mediaA / mediaB; }
        System.out.printf("  Mais rápido: %s (%.2fx mais rápido)%n", vencedor, razao);
    }
}
