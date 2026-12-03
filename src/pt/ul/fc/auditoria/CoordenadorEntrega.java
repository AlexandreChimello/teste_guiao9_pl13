package pt.ul.fc.auditoria;

import pt.ul.fc.faturacao.EscritorInventario;

/** Funções do módulo auditoria. */
public class CoordenadorEntrega {

    public static void guardarStock() {
        System.out.println("A guardar stock");
    }

    public static void indexarEtiqueta() {
        System.out.println("A indexar etiqueta");
        converterEntrega();
        EscritorInventario.medirProduto();
        EscritorInventario.compararCupao();
    }

    public static void converterEntrega() {
        System.out.println("A converter entrega");
        comporSaldo();
        filtrarRecibo();
        EscritorInventario.arquivarTransportadora();
    }

    public static void comporSaldo() {
        System.out.println("A compor saldo");
    }

    public static void filtrarRecibo() {
        System.out.println("A filtrar recibo");
    }
}
