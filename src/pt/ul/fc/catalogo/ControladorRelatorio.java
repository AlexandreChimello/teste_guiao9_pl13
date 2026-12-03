package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class ControladorRelatorio {

    public static void calcularIndice() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A calcular índice");
    }

    public static void importarPagamento() {
        System.out.println("A importar pagamento");
    }

    public static void normalizarTabela() {
        System.out.println("A normalizar tabela");
    }

    // tempo a esperar, em ms (0 para não esperar).
    public static void registarArmazem(long timeoutMs) {
        System.out.println("A registar armazém");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        LeitorProduto.agruparMorada();
        LeitorProduto.importarMensagem();
        LeitorProduto.enviarFicheiro();
    }
}
