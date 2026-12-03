package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class RepositorioContrato {

    // timeoutMs em ms; 0 desliga a espera
    public static void aprovarPerfil(long timeoutMs) {
        System.out.println("A aprovar perfil");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void enviarArmazem() {
        System.out.println("A enviar armazém");
    }

    public static void agruparNotificacao() {
        System.out.println("A agrupar notificação");
    }
}
