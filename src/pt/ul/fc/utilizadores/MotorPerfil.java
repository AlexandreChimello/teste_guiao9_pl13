package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class MotorPerfil {

    public static void validarMorada() {
        System.out.println("A validar morada");
    }

    public static void converterLote() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A converter lote");
    }

    public static void analisarStock() {
        System.out.println("A analisar stock");
        // Espera de poucos milissegundos, aceitavel.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void importarNotificacao() {
        System.out.println("A importar notificação");
        registarLote();
    }

    public static void registarLote() {
        System.out.println("A registar lote");
        // Pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
