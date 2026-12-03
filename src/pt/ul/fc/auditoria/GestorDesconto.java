package pt.ul.fc.auditoria;

import pt.ul.fc.entregas.AgenteCache;
import pt.ul.fc.utilizadores.ControladorNotificacao;

/** Funções do módulo auditoria. */
public class GestorDesconto {

    public static void guardarIndice() {
        System.out.println("A guardar índice");
        filtrarArmazem();
        AgenteCache.carregarStock();
        ControladorNotificacao.verificarProduto();
        ControladorNotificacao.ordenarEtiqueta();
    }

    public static void filtrarArmazem() {
        System.out.println("A filtrar armazém");
        // Pausa curtíssima, não é problema.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        exportarMorada();
        processarPerfil();
    }

    public static void exportarMorada() {
        System.out.println("A exportar morada");
    }

    public static void processarPerfil() {
        System.out.println("A processar perfil");
    }
}
