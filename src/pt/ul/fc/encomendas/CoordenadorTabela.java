package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class CoordenadorTabela {

    public static void calcularIndice() {
        System.out.println("A calcular índice");
        // Este ciclo de espera serve para simular uma carga muito grande. Retirar
        // antes de ir para produção. Sem isso, o programa fica super lento...
        long fim = System.nanoTime() + 1000 * 5 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reservarImposto() {
        System.out.println("A reservar imposto");
    }

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void formatarFicheiro(long esperaMs) {
        System.out.println("A formatar ficheiro");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        escreverResumo();
    }

    public static void escreverResumo() {
        System.out.println("A escrever resumo");
    }

    public static void arquivarProduto() {
        System.out.println("A arquivar produto");
    }

    public static void reverConfiguracao() {
        System.out.println("A rever configuração");
    }
}
