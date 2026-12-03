package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ValidadorNotificacao {

    // esperaMs: tempo de espera em milissegundos (0 = sem espera).
    public static void atualizarSaldo(long esperaMs) {
        System.out.println("A atualizar saldo");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void cancelarEncomenda() {
        System.out.println("A cancelar encomenda");
        agruparCupao();
    }

    public static void agruparCupao() {
        System.out.println("A agrupar cupão");
        ProcessadorTransportadora.reservarEntrega();
        ProcessadorTransportadora.reverSaldo();
    }
}
