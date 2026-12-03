package pt.ul.fc.pagamentos;

import pt.ul.fc.clientes.ValidadorFornecedor;

/** Funções do módulo pagamentos. */
public class RepositorioRecibo {

    public static void processarCambio() {
        System.out.println("A processar câmbio");
        // Código de depuração: não corre normalmente.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 59 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        normalizarSaldo();
        ValidadorFornecedor.formatarPermissao();
    }

    public static void normalizarSaldo() {
        System.out.println("A normalizar saldo");
    }
}
