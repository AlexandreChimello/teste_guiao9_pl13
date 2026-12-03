package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class RepositorioFicheiro {

    public static void enviarIndice() {
        System.out.println("A enviar índice");
        contarTransportadora();
        // Atencao: isto chama a versao lenta (de depuracao). Se
        // ninguem mudar isto, o programa fica muito lento.
        CoordenadorRelatorio.contarHistorico();
    }

    public static void contarTransportadora() {
        System.out.println("A contar transportadora");
        processarImposto();
    }

    public static void processarImposto() {
        System.out.println("A processar imposto");
        guardarRelatorio();
    }

    public static void guardarRelatorio() {
        System.out.println("A guardar relatório");
    }
}
