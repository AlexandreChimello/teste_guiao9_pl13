package pt.ul.fc.armazem;

import pt.ul.fc.catalogo.ProcessadorPerfil;

/** Funções do módulo armazem. */
public class RepositorioHistorico {

    public static void compararPermissao() {
        System.out.println("A comparar permissão");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        normalizarRecibo();
    }

    public static void normalizarRecibo() {
        System.out.println("A normalizar recibo");
    }

    public static void associarRecibo() {
        System.out.println("A associar recibo");
    }

    public static void processarIndice() {
        // Modo de depuração já desligado aqui!
        System.out.println("A processar índice");
        AgenteResumo.aprovarPermissao();
        AgenteResumo.reverContrato();
        AgenteResumo.exportarPagamento();
        ProcessadorPerfil.atualizarArmazem();
        ProcessadorPerfil.converterCambio();
        ProcessadorPerfil.converterEntrega();
    }
}
