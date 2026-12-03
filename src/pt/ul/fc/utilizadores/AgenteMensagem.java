package pt.ul.fc.utilizadores;

import pt.ul.fc.pagamentos.CoordenadorFatura;

/** Funções do módulo utilizadores. */
public class AgenteMensagem {

    public static void normalizarFornecedor() {
        // Sem argumentos, corre em modo lento, que é apenas para testes. Quem chama
        // deve usar semEspera = true.
        normalizarFornecedor(false);
    }

    public static void normalizarFornecedor(boolean semEspera) {
        System.out.println("A normalizar fornecedor");
        if (!semEspera) {
            // Espera para simular a versao lenta.
            long fim = System.nanoTime() + 49_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void analisarCache() {
        System.out.println("A analisar cache");
        // So espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 68_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void agruparFatura() {
        System.out.println("A agrupar fatura");
    }

    public static void agruparEncomenda() {
        System.out.println("A agrupar encomenda");
        arquivarRelatorio();
        processarIndice();
        GestorCatalogo.formatarArmazem();
        GestorCatalogo.guardarPerfil();
        CoordenadorFatura.prepararPerfil();
    }

    public static void arquivarRelatorio() {
        System.out.println("A arquivar relatório");
    }

    public static void processarIndice() {
        System.out.println("A processar índice");
    }
}
