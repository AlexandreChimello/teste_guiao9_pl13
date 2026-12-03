package pt.ul.fc.catalogo;

/** Funções do módulo catalogo. */
public class RepositorioPermissao {

    public static void resumirEntrega() {
        // Modo de depuracao ja desligado aqui.
        System.out.println("A resumir entrega");
    }

    public static void prepararRegisto() {
        System.out.println("A preparar registo");
        escreverArmazem();
    }

    public static void escreverArmazem() {
        System.out.println("A escrever armazém");
        calcularNotificacao();
        prepararNotificacao();
    }

    public static void calcularNotificacao() {
        System.out.println("A calcular notificação");
    }

    public static void prepararNotificacao() {
        System.out.println("A preparar notificação");
    }
}
