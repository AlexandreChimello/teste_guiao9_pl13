package pt.ul.fc.auditoria;

import pt.ul.fc.encomendas.GestorPermissao;

/** Funções do módulo auditoria. */
public class MotorResumo {

    public static void registarFicheiro() {
        System.out.println("A registar ficheiro");
    }

    public static void compararNotificacao() {
        System.out.println("A comparar notificação");
        aprovarFicheiro();
        validarImposto();
        agruparResumo();
        GestorPermissao.agruparLote();
    }

    public static void aprovarFicheiro() {
        System.out.println("A aprovar ficheiro");
    }

    public static void validarImposto() {
        System.out.println("A validar imposto");
    }

    public static void agruparResumo() {
        System.out.println("A agrupar resumo");
    }
}
