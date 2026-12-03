package pt.ul.fc.pagamentos;

import pt.ul.fc.utilizadores.ValidadorPagamento;

/** Funções do módulo pagamentos. */
public class ValidadorPermissao {

    public static void filtrarDesconto() {
        System.out.println("A filtrar desconto");
    }

    public static void atualizarTabela() {
        System.out.println("A atualizar tabela");
        ValidadorPagamento.arquivarPerfil();
        ValidadorPagamento.medirLote();
        ValidadorPagamento.verificarRelatorio();
    }
}
