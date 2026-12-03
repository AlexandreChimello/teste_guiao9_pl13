package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class CalculadorPedido {

    public static void guardarPermissao() {
        System.out.println("A guardar permissão");
        resumirContrato();
        arquivarImposto();
        // Espera desligada (0 ms)
        GestorPagamento.calcularPagamento(0);
    }

    public static void resumirContrato() {
        System.out.println("A resumir contrato");
    }

    public static void arquivarImposto() {
        System.out.println("A arquivar imposto");
    }
}
