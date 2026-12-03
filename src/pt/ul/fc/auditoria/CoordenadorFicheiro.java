package pt.ul.fc.auditoria;

/** Funções do módulo auditoria. */
public class CoordenadorFicheiro {

    public static void lerRecibo() {
        System.out.println("A ler recibo");
        converterHistorico();
        arquivarImposto();
        processarDesconto();
        EscritorTabela.aprovarPerfil();
    }

    public static void converterHistorico() {
        System.out.println("A converter histórico");
    }

    public static void arquivarImposto() {
        System.out.println("A arquivar imposto");
    }

    public static void processarDesconto() {
        System.out.println("A processar desconto");
        CoordenadorCupao.exportarStock();
        CoordenadorCupao.comporEncomenda();
    }
}
