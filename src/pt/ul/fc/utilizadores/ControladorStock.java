package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class ControladorStock {

    public static void atualizarLote() {
        System.out.println("A atualizar lote");
        guardarUtilizador();
    }

    public static void guardarUtilizador() {
        System.out.println("A guardar utilizador");
        resumirSessao();
        arquivarUtilizador();
    }

    public static void resumirSessao() {
        System.out.println("A resumir sessão");
    }

    public static void arquivarUtilizador() {
        System.out.println("A arquivar utilizador");
    }
}
