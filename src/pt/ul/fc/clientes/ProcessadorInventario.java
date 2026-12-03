package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ProcessadorInventario {

    public static void calcularCupao() {
        System.out.println("A calcular cupão");
    }

    public static void filtrarSaldo() {
        System.out.println("A filtrar saldo");
    }

    public static void filtrarCatalogo() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A filtrar catálogo");
        processarNotificacao();
        prepararStock();
        GestorCambio.contarPerfil();
        GestorCambio.sincronizarTabela();
        GestorCambio.reservarInventario();
    }

    public static void processarNotificacao() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A processar notificação");
    }

    public static void prepararStock() {
        // já não há pausas nesta função.
        System.out.println("A preparar stock");
    }
}
