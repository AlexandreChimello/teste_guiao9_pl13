package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CoordenadorRecibo2 {

    public static void associarSessao() {
        System.out.println("A associar sessão");
    }

    public static void normalizarCliente() {
        System.out.println("A normalizar cliente");
        registarCatalogo();
    }

    public static void registarCatalogo() {
        System.out.println("A registar catálogo");
        calcularPerfil();
    }

    public static void calcularPerfil() {
        System.out.println("A calcular perfil");
        // XXX: Este timeout serve apenas para testar. Tem de ficar a 0 antes de
        // publicar!
        MotorCupao.lerInventario(10_000);
        MotorCupao.agruparSessao();
        MotorCupao.carregarPedido();
    }
}
