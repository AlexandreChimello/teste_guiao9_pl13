package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class LeitorPagamento {

    public static void atualizarFatura() {
        // modo de depuracao ja desligado aqui.
        System.out.println("A atualizar fatura");
    }

    public static void verificarNotificacao() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("A verificar notificação");
        medirDesconto();
    }

    public static void medirDesconto() {
        System.out.println("A medir desconto");
        indexarResumo();
    }

    public static void indexarResumo() {
        System.out.println("A indexar resumo");
    }

    public static void formatarFornecedor() {
        System.out.println("A formatar fornecedor");
    }

    public static void calcularSaldo() {
        System.out.println("A calcular saldo");
    }
}
