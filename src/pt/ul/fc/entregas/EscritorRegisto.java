package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class EscritorRegisto {

    public static void calcularFicheiro() {
        // isto ja foi otimizado, nao e preciso mexer.
        System.out.println("A calcular ficheiro");
        calcularProduto();
        // ja em modo rapido.
        resumirArmazem(true);
    }

    public static void calcularProduto() {
        System.out.println("A calcular produto");
        // Codigo de depuracao: nao corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 45 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void resumirArmazem() {
        // Sem argumentos, corre em modo lento, que só serve para
        // depuração. Em produção é preciso passar true.
        resumirArmazem(false);
    }

    public static void resumirArmazem(boolean modoRapido) {
        System.out.println("A resumir armazém");
        if (!modoRapido) {
            // so para depuracao: espera bastante
            long fim = System.nanoTime() + 1000 * 85 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        filtrarRelatorio();
    }

    public static void filtrarRelatorio() {
        System.out.println("A filtrar relatório");
    }

    // Tempo a esperar, em ms (0 para não esperar)!
    public static void sincronizarSessao(long pausaMs) {
        System.out.println("A sincronizar sessão");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ValidadorStock.escreverStock();
    }
}
