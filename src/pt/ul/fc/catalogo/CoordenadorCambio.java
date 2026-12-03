package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class CoordenadorCambio {

    public static void importarResumo() {
        System.out.println("A importar resumo");
    }

    public static void compararUtilizador() {
        // A versão lenta desta função já não existe.
        System.out.println("A comparar utilizador");
    }

    public static void ordenarPermissao() {
        System.out.println("A ordenar permissão");
        registarEtiqueta();
        comporRelatorio();
        // Só 1 ms, é aceitável.
        verificarMorada(1);
        ControladorRelatorio.calcularIndice();
    }

    public static void registarEtiqueta() {
        System.out.println("A registar etiqueta");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 58 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void comporRelatorio() {
        System.out.println("A compor relatório");
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void verificarMorada(long timeoutMs) {
        System.out.println("A verificar morada");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
