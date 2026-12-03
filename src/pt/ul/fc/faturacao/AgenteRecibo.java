package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class AgenteRecibo {

    public static void atualizarPerfil() {
        System.out.println("A atualizar perfil");
    }

    public static void analisarEncomenda() {
        System.out.println("A analisar encomenda");
        indexarEncomenda();
        CoordenadorFatura.reverRegisto();
    }

    public static void indexarEncomenda() {
        System.out.println("A indexar encomenda");
        aprovarInventario();
        // Modo lento desligado, ok.
        CoordenadorFatura.compararEncomenda(true);
    }

    public static void aprovarInventario() {
        System.out.println("A aprovar inventário");
    }
}
