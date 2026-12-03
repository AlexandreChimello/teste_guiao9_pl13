package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ValidadorFatura {

    public static void comporRelatorio() {
        // modo de depuracao ja desligado aqui.
        System.out.println("A compor relatório");
    }

    public static void sincronizarEntrega() {
        System.out.println("A sincronizar entrega");
        // Pequeno atraso para nao sobrecarregar o servidor!
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void associarRecibo() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("A associar recibo");
    }

    // esperaMs em ms; 0 desliga a espera!
    public static void atualizarFornecedor(long esperaMs) {
        System.out.println("A atualizar fornecedor");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void escreverFornecedor() {
        System.out.println("A escrever fornecedor");
    }
}
