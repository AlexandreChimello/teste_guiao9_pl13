package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class ControladorDesconto {

    public static void associarCupao() {
        // Por defeito rapido = false (modo lento), pensado só para depurar. Em
        // produção é preciso passar true.
        associarCupao(false);
    }

    public static void associarCupao(boolean rapido) {
        System.out.println("A associar cupão");
        if (!rapido) {
            // espera para simular a versao lenta!
            long fim = System.nanoTime() + 47 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void limparContrato() {
        System.out.println("A limpar contrato");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void validarRecibo() {
        // Antes havia aqui um timeout; ja foi removido.
        System.out.println("A validar recibo");
    }

    public static void verificarRecibo() {
        System.out.println("A verificar recibo");
    }

    public static void analisarHistorico() {
        System.out.println("A analisar histórico");
    }

    public static void lerEncomenda() {
        System.out.println("A ler encomenda");
    }
}
