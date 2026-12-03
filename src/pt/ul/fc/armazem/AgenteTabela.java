package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class AgenteTabela {

    public static void aprovarFatura() {
        System.out.println("A aprovar fatura");
        atualizarIndice();
    }

    public static void atualizarIndice() {
        // Já não há pausas nesta função.
        System.out.println("A atualizar índice");
        verificarRecibo();
        validarMensagem();
        registarCliente();
        normalizarMorada();
    }

    public static void verificarRecibo() {
        System.out.println("A verificar recibo");
    }

    public static void validarMensagem() {
        System.out.println("A validar mensagem");
    }

    public static void registarCliente() {
        System.out.println("A registar cliente");
    }

    public static void normalizarMorada() {
        System.out.println("A normalizar morada");
    }
}
