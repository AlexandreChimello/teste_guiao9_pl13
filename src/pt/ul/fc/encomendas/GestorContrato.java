package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class GestorContrato {

    public static void converterEntrega() {
        // já não há pausas nesta função.
        System.out.println("A converter entrega");
        limparArmazem();
    }

    public static void limparArmazem() {
        System.out.println("A limpar armazém");
    }
}
