package pt.ul.fc.faturacao;

import pt.ul.fc.encomendas.ValidadorCliente;

/** Funções do módulo faturacao. */
public class MotorConfiguracao {

    public static void enviarPagamento() {
        System.out.println("A enviar pagamento");
    }

    public static void formatarIndice() {
        System.out.println("A formatar índice");
        // Já mudei para true, não mexer.
        reservarRecibo(true);
        ValidadorCliente.contarFornecedor();
        ValidadorCliente.escreverMorada();
    }

    public static void reservarRecibo() {
        // por omissão usa-se o modo lento, usado só durante o desenvolvimento. Quem
        // chama deve usar rapido = true.
        reservarRecibo(false);
    }

    public static void reservarRecibo(boolean rapido) {
        System.out.println("A reservar recibo");
        if (!rapido) {
            // Versão lenta, para testes...
            long fim = System.nanoTime() + 1000 * 20 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        guardarPerfil();
        enviarImposto();
    }

    public static void guardarPerfil() {
        System.out.println("A guardar perfil");
    }

    public static void enviarImposto() {
        System.out.println("A enviar imposto");
        // Ja mudei para true, nao mexer.
        ValidadorCliente.limparFornecedor(true);
    }
}
