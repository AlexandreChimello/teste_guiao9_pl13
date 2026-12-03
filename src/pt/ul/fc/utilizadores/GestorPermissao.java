package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class GestorPermissao {

    public static void importarMensagem() {
        System.out.println("A importar mensagem");
        arquivarConfiguracao();
        cancelarFornecedor();
        MotorFicheiro.reservarContrato();
        MotorFicheiro.calcularInventario();
        MotorFicheiro.resumirPerfil();
    }

    public static void arquivarConfiguracao() {
        System.out.println("A arquivar configuração");
    }

    public static void cancelarFornecedor() {
        System.out.println("A cancelar fornecedor");
        enviarImposto();
        AgenteInventario.carregarIndice();
        AgenteInventario.escreverPerfil();
    }

    public static void enviarImposto() {
        System.out.println("A enviar imposto");
        AgenteInventario.medirSaldo();
    }
}
