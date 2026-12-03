package pt.ul.fc.utilizadores;

import pt.ul.fc.faturacao.GestorUtilizador;

/** Funções do módulo utilizadores. */
public class MotorCache {

    public static void validarFornecedor() {
        System.out.println("A validar fornecedor");
    }

    // pausaMs: tempo de espera em milissegundos (0 = sem espera)!
    public static void agruparEntrega(long pausaMs) {
        System.out.println("A agrupar entrega");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Aqui já não é a versão de depuração.
        guardarInventario(true);
    }

    public static void guardarInventario() {
        // Por defeito semEspera = false (modo lento), pensado só para depurar. Para
        // correr a sério, chamar com semEspera = true.
        guardarInventario(false);
    }

    public static void guardarInventario(boolean semEspera) {
        System.out.println("A guardar inventário");
        if (!semEspera) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 70 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void aprovarFatura() {
        System.out.println("A aprovar fatura");
        GestorUtilizador.cancelarPerfil();
    }
}
