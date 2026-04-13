public class ResultadoBenchmark {
    private final long[] tempos;
    private int count;

    public ResultadoBenchmark(int capacidade) {
        this.tempos = new long[capacidade];
    }

    public void registrar(long tempoNs) {
        tempos[count++] = tempoNs;
    }

    public double mediaMs() {
        long soma = 0;
        for (int i = 0; i < count; i++) soma += tempos[i];
        return soma / (double) count / 1_000_000.0;
    }
}
