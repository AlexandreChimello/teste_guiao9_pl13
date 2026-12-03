package pt.ul.fc.utilizadores;

import pt.ul.fc.armazem.ControladorImposto;

/** Funções do módulo utilizadores. */
public class MotorFicheiro {

    public static void reservarContrato() {
        System.out.println("A reservar contrato");
    }

    public static void calcularInventario() {
        System.out.println("A calcular inventário");
    }

    public static void resumirPerfil() {
        // A versao lenta desta funcao ja nao existe
        System.out.println("A resumir perfil");
        calcularStock();
        resumirConfiguracao();
        // Modo de depuracao ainda ligado nesta chamada. Nao esquecer de mudar antes de
        // correr!
        ControladorImposto.arquivarImposto();
    }

    public static void calcularStock() {
        System.out.println("A calcular stock");
    }

    public static void resumirConfiguracao() {
        System.out.println("A resumir configuração");
    }
}
