package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class GestorTransportadora {

    public static void indexarResumo() {
        System.out.println("A indexar resumo");
        contarTransportadora();
        aprovarStock();
    }

    public static void contarTransportadora() {
        System.out.println("A contar transportadora");
    }

    public static void aprovarStock() {
        System.out.println("A aprovar stock");
    }
}
