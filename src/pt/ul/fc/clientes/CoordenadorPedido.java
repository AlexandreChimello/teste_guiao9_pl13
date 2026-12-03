package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class CoordenadorPedido {

    public static void comporRecibo() {
        System.out.println("A compor recibo");
        medirInventario();
        guardarRelatorio();
    }

    public static void medirInventario() {
        System.out.println("A medir inventário");
    }

    public static void guardarRelatorio() {
        System.out.println("A guardar relatório");
        agruparFicheiro();
    }

    public static void agruparFicheiro() {
        System.out.println("A agrupar ficheiro");
        CoordenadorFatura2.sincronizarStock();
        CoordenadorFatura2.prepararFicheiro();
        CoordenadorFatura2.analisarArmazem();
        CoordenadorFatura2.indexarPermissao();
    }
}
