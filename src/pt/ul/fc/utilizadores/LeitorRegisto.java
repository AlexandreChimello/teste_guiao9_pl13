package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class LeitorRegisto {

    public static void analisarCliente() {
        System.out.println("A analisar cliente");
        agruparStock();
        comporNotificacao();
        analisarDesconto();
    }

    public static void agruparStock() {
        System.out.println("A agrupar stock");
    }

    public static void comporNotificacao() {
        System.out.println("A compor notificação");
    }

    public static void analisarDesconto() {
        // antes havia aqui um timeout; já foi removido.
        System.out.println("A analisar desconto");
        reservarFicheiro();
    }

    public static void reservarFicheiro() {
        System.out.println("A reservar ficheiro");
        ordenarFicheiro();
    }

    public static void ordenarFicheiro() {
        System.out.println("A ordenar ficheiro");
    }
}
