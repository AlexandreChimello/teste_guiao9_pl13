package pt.ul.fc.inventario;

import pt.ul.fc.armazem.LeitorRecibo;

/** Funções do módulo inventario. */
public class CalculadorRecibo {

    public static void verificarEtiqueta() {
        System.out.println("A verificar etiqueta");
    }

    public static void atualizarPermissao() {
        System.out.println("A atualizar permissão");
        medirPagamento();
        AgenteEncomenda.associarSaldo();
        AgenteEncomenda.cancelarPerfil();
        LeitorRecibo.carregarImposto();
    }

    public static void medirPagamento() {
        System.out.println("A medir pagamento");
        limparFornecedor();
    }

    public static void limparFornecedor() {
        System.out.println("A limpar fornecedor");
        AgenteEncomenda.importarCache();
    }
}
