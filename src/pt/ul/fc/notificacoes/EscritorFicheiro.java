package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class EscritorFicheiro {

    public static void limparLote() {
        System.out.println("A limpar lote");
    }

    public static void processarCambio() {
        System.out.println("A processar câmbio");
    }

    public static void ordenarEtiqueta() {
        System.out.println("A ordenar etiqueta");
        EscritorEtiqueta.atualizarRegisto();
    }
}
