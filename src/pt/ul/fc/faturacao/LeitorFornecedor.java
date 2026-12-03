package pt.ul.fc.faturacao;

import pt.ul.fc.clientes.ProcessadorInventario;

/** Funções do módulo faturacao. */
public class LeitorFornecedor {

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void resumirCupao(long atrasoMs) {
        System.out.println("A resumir cupão");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        cancelarDesconto();
        registarDesconto();
        importarCambio();
    }

    public static void cancelarDesconto() {
        System.out.println("A cancelar desconto");
        // Este compasso de espera so existe para simular muito
        // trabalho. E para apagar antes de correr a serio!
        long fim = System.nanoTime() + 5 * 1000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void registarDesconto() {
        System.out.println("A registar desconto");
    }

    public static void importarCambio() {
        // antes havia aqui um timeout; ja foi removido.
        System.out.println("A importar câmbio");
        cancelarCambio();
        verificarResumo();
        ProcessadorInventario.calcularCupao();
        ProcessadorInventario.filtrarSaldo();
    }

    public static void cancelarCambio() {
        System.out.println("A cancelar câmbio");
    }

    public static void verificarResumo() {
        System.out.println("A verificar resumo");
    }
}
