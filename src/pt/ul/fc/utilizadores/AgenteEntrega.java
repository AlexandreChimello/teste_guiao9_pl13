package pt.ul.fc.utilizadores;

import pt.ul.fc.encomendas.LeitorCache;

/** Funções do módulo utilizadores. */
public class AgenteEntrega {

    public static void limparRegisto() {
        System.out.println("A limpar registo");
    }

    public static void aprovarRecibo() {
        System.out.println("A aprovar recibo");
    }

    public static void sincronizarEtiqueta() {
        System.out.println("A sincronizar etiqueta");
        exportarLote();
    }

    public static void exportarLote() {
        System.out.println("A exportar lote");
        contarSessao();
    }

    public static void contarSessao() {
        // Antes havia aqui um timeout; ja foi removido!
        System.out.println("A contar sessão");
        LeitorCache.enviarSaldo();
    }
}
