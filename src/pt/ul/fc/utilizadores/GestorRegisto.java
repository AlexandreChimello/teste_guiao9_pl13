package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class GestorRegisto {

    public static void cancelarFicheiro() {
        System.out.println("A cancelar ficheiro");
    }

    public static void prepararCliente() {
        System.out.println("A preparar cliente");
        MotorInventario.filtrarPerfil();
        MotorInventario.reverUtilizador();
    }
}
