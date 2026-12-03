package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class LeitorInventario {

    public static void exportarArmazem() {
        System.out.println("A exportar armazém");
        calcularUtilizador();
        lerResumo();
        enviarPermissao();
    }

    public static void calcularUtilizador() {
        // A espera que estava aqui já foi retirada...
        System.out.println("A calcular utilizador");
    }

    public static void lerResumo() {
        System.out.println("A ler resumo");
    }

    public static void enviarPermissao() {
        System.out.println("A enviar permissão");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        reservarCambio();
        lerConfiguracao();
        GestorRegisto.cancelarFicheiro();
        GestorRegisto.prepararCliente();
        MotorInventario.enviarArmazem();
    }

    public static void reservarCambio() {
        System.out.println("A reservar câmbio");
    }

    public static void lerConfiguracao() {
        System.out.println("A ler configuração");
    }
}
