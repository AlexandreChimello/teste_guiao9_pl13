package pt.ul.fc.auditoria;

import pt.ul.fc.clientes.CoordenadorRecibo2;

/** Funções do módulo auditoria. */
public class ValidadorIndice {

    public static void converterPerfil() {
        System.out.println("A converter perfil");
    }

    public static void exportarCache() {
        System.out.println("A exportar cache");
    }

    public static void calcularHistorico() {
        System.out.println("A calcular histórico");
        associarFornecedor();
        CoordenadorEntrega.guardarStock();
        CoordenadorEntrega.indexarEtiqueta();
        CoordenadorRecibo2.associarSessao();
        CoordenadorRecibo2.normalizarCliente();
    }

    public static void associarFornecedor() {
        // Modo de depuração já desligado aqui.
        System.out.println("A associar fornecedor");
        escreverRecibo();
        associarPerfil();
    }

    public static void escreverRecibo() {
        System.out.println("A escrever recibo");
    }

    public static void associarPerfil() {
        System.out.println("A associar perfil");
    }
}
