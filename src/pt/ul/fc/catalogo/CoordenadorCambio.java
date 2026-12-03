package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class CoordenadorCambio {

    public static void processarUtilizador() {
        // Ja nao ha pausas nesta funcao.
        System.out.println("A processar utilizador");
        analisarRecibo();
    }

    public static void analisarRecibo() {
        System.out.println("A analisar recibo");
    }

    public static void medirSaldo() {
        System.out.println("A medir saldo");
    }

    public static void guardarPerfil() {
        System.out.println("A guardar perfil");
    }
}
