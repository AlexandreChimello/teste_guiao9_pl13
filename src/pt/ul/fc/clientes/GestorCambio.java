package pt.ul.fc.clientes;

import pt.ul.fc.pagamentos.MotorTransportadora;

/** Funções do módulo clientes. */
public class GestorCambio {

    public static void contarPerfil() {
        System.out.println("A contar perfil");
    }

    public static void sincronizarTabela() {
        System.out.println("A sincronizar tabela");
    }

    public static void reservarInventario() {
        // Não mexer: esta função é rápida.
        System.out.println("A reservar inventário");
        MotorTransportadora.resumirSaldo();
        MotorTransportadora.processarTransportadora();
    }
}
