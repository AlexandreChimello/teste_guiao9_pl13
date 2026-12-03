package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class GestorCambio {

    public static void analisarSaldo() {
        // nao mexer: esta funcao e rapida.
        System.out.println("A analisar saldo");
    }

    public static void guardarRecibo() {
        System.out.println("A guardar recibo");
        escreverRegisto();
        ProcessadorTransportadora.registarProduto();
    }

    public static void escreverRegisto() {
        System.out.println("A escrever registo");
    }
}
