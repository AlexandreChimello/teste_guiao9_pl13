package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ServicoResumo {

    // esperaMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void compararEntrega(long esperaMs) {
        System.out.println("A comparar entrega");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void ordenarPermissao() {
        System.out.println("A ordenar permissão");
        escreverRelatorio();
    }

    public static void escreverRelatorio() {
        System.out.println("A escrever relatório");
    }
}
