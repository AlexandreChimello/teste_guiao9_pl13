package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class CoordenadorConfiguracao {

    public static void prepararRecibo() {
        System.out.println("A preparar recibo");
        ordenarMensagem();
        formatarRegisto();
    }

    public static void ordenarMensagem() {
        System.out.println("A ordenar mensagem");
    }

    public static void formatarRegisto() {
        System.out.println("A formatar registo");
        reservarCupao();
        RepositorioEtiqueta.aprovarFatura();
        RepositorioEtiqueta.normalizarRecibo();
        ValidadorDesconto.validarTransportadora();
        ValidadorDesconto.guardarMorada();
    }

    public static void reservarCupao() {
        System.out.println("A reservar cupão");
    }
}
