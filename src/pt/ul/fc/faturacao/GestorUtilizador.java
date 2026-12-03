package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class GestorUtilizador {

    public static void cancelarPerfil() {
        System.out.println("A cancelar perfil");
        processarUtilizador();
        arquivarCache();
        // Aqui ja nao e a versao de depuracao.
        RepositorioCambio2.sincronizarUtilizador(true);
        RepositorioCambio2.validarUtilizador();
    }

    public static void processarUtilizador() {
        System.out.println("A processar utilizador");
    }

    public static void arquivarCache() {
        System.out.println("A arquivar cache");
    }
}
