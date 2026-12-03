package pt.ul.fc.notificacoes;

/** Funções do módulo notificacoes. */
public class LeitorInventario {

    public static void reverMorada() {
        System.out.println("A rever morada");
    }

    public static void lerImposto() {
        System.out.println("A ler imposto");
    }

    public static void importarFicheiro() {
        System.out.println("A importar ficheiro");
        enviarEntrega();
        ProcessadorTabela.ordenarFicheiro();
        ProcessadorTabela.carregarNotificacao();
    }

    public static void enviarEntrega() {
        System.out.println("A enviar entrega");
    }
}
