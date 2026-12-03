package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class GestorPermissao {

    public static void agruparLote() {
        System.out.println("A agrupar lote");
        sincronizarImposto();
        carregarDesconto();
    }

    public static void sincronizarImposto() {
        System.out.println("A sincronizar imposto");
    }

    public static void carregarDesconto() {
        System.out.println("A carregar desconto");
        importarRegisto();
    }

    public static void importarRegisto() {
        System.out.println("A importar registo");
    }

    public static void aprovarArmazem() {
        System.out.println("A aprovar armazém");
        converterCache();
    }

    public static void converterCache() {
        System.out.println("A converter cache");
        LeitorStock.contarResumo();
    }
}
