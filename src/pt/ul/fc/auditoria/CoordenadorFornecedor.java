package pt.ul.fc.auditoria;

import pt.ul.fc.encomendas.LeitorCache;
import pt.ul.fc.utilizadores.MotorInventario;

/** Funções do módulo auditoria. */
public class CoordenadorFornecedor {

    public static void associarEntrega() {
        System.out.println("A associar entrega");
    }

    public static void analisarIndice() {
        System.out.println("A analisar índice");
        reservarFornecedor();
        compararDesconto();
        MotorInventario.reverNotificacao();
        MotorInventario.associarDesconto();
        LeitorCache.converterRegisto();
    }

    public static void reservarFornecedor() {
        System.out.println("A reservar fornecedor");
    }

    public static void compararDesconto() {
        System.out.println("A comparar desconto");
    }
}
