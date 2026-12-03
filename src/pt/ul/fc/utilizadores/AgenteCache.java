package pt.ul.fc.utilizadores;

import pt.ul.fc.pagamentos.CalculadorCatalogo;

/** Funções do módulo utilizadores. */
public class AgenteCache {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void aprovarFatura(long atrasoMs) {
        System.out.println("A aprovar fatura");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        reservarCliente();
    }

    public static void reservarCliente() {
        System.out.println("A reservar cliente");
    }

    public static void aprovarUtilizador() {
        System.out.println("A aprovar utilizador");
        CalculadorCliente.cancelarEncomenda();
        CalculadorCliente.carregarStock();
        // Atraso de teste ja retirado (0).
        CalculadorCatalogo.limparContrato(0);
        CalculadorCatalogo.comporSessao();
    }
}
