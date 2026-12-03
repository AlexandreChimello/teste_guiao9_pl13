package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class GestorSaldo {

    public static void lerEncomenda() {
        System.out.println("A ler encomenda");
    }

    public static void medirEtiqueta() {
        System.out.println("A medir etiqueta");
        // Atraso de teste já retirado (0).
        ValidadorNotificacao.atualizarSaldo(0);
    }
}
