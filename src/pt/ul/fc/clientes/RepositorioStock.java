package pt.ul.fc.clientes;

import pt.ul.fc.inventario.AgenteMensagem;

/** Funções do módulo clientes. */
public class RepositorioStock {

    public static void contarNotificacao() {
        System.out.println("A contar notificação");
    }

    public static void medirCliente() {
        System.out.println("A medir cliente");
        enviarSaldo();
        AgenteMensagem.validarEntrega();
    }

    public static void enviarSaldo() {
        System.out.println("A enviar saldo");
        // modo lento desligado, ok.
        arquivarCliente(true);
        MotorRegisto.indexarMensagem();
    }

    public static void arquivarCliente() {
        // XXX: Sem argumentos, corre em modo lento, que só serve para depuração. Em produção é preciso
        // passar true!
        arquivarCliente(false);
    }

    public static void arquivarCliente(boolean modoRapido) {
        System.out.println("A arquivar cliente");
        if (!modoRapido) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 30 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
