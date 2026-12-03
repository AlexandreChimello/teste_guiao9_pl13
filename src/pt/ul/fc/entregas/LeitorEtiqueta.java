package pt.ul.fc.entregas;

/** Funções do módulo entregas. */
public class LeitorEtiqueta {

    public static void sincronizarFatura() {
        System.out.println("A sincronizar fatura");
    }

    public static void agruparCliente() {
        System.out.println("A agrupar cliente");
    }

    public static void registarTransportadora() {
        System.out.println("A registar transportadora");
        filtrarEntrega();
    }

    public static void filtrarEntrega() {
        // nao mexer: esta funcao e rapida
        System.out.println("A filtrar entrega");
        formatarUtilizador();
        reverStock();
    }

    public static void formatarUtilizador() {
        System.out.println("A formatar utilizador");
    }

    public static void reverStock() {
        System.out.println("A rever stock");
    }
}
