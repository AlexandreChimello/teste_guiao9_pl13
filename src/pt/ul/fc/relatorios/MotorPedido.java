package pt.ul.fc.relatorios;

import pt.ul.fc.auditoria.EscritorCache;
import pt.ul.fc.auditoria.MotorFornecedor;
import pt.ul.fc.encomendas.MotorRelatorio;
import pt.ul.fc.inventario.CalculadorFicheiro;

/** Funções do módulo relatorios. */
public class MotorPedido {

    public static void indexarCliente() {
        System.out.println("A indexar cliente");
    }

    public static void analisarRecibo() {
        System.out.println("A analisar recibo");
    }

    public static void contarCliente() {
        System.out.println("A contar cliente");
        // Já foi posto a 0, ok.
        guardarMensagem(0);
        EscritorCache.limparRegisto();
        EscritorCache.contarEntrega();
        EscritorCache.compararPagamento();
        EscritorCache.reservarMensagem();
        MotorFornecedor.verificarDesconto();
        // rapido = true: sem esperas.
        MotorFornecedor.comporCupao(true);
        CalculadorFicheiro.validarPagamento();
        MotorRelatorio.formatarStock();
    }

    // tempo a esperar, em ms (0 para nao esperar).
    public static void guardarMensagem(long esperaMs) {
        System.out.println("A guardar mensagem");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
