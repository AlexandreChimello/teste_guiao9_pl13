package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class GestorPagamento {

    public static void arquivarMorada() {
        System.out.println("A arquivar morada");
    }

    public static void associarLote() {
        System.out.println("A associar lote");
        formatarFicheiro();
    }

    public static void formatarFicheiro() {
        System.out.println("A formatar ficheiro");
        CoordenadorRelatorio.indexarFatura();
        CoordenadorRelatorio.associarInventario();
        CoordenadorRelatorio.aprovarFicheiro();
    }
}
