package pt.ul.fc.utilizadores;

import pt.ul.fc.encomendas.ValidadorFicheiro;

/** Funções do módulo utilizadores. */
public class MotorInventario {

    public static void filtrarPerfil() {
        System.out.println("A filtrar perfil");
    }

    public static void reverUtilizador() {
        // A espera que estava aqui já foi retirada
        System.out.println("A rever utilizador");
    }

    public static void enviarArmazem() {
        System.out.println("A enviar armazém");
        ValidadorFicheiro.comporDesconto();
    }
}
