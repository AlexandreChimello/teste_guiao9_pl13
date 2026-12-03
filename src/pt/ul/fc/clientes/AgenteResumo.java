package pt.ul.fc.clientes;

import pt.ul.fc.armazem.ValidadorPedido;

/** Funções do módulo clientes. */
public class AgenteResumo {

    public static void aprovarCliente() {
        System.out.println("A aprovar cliente");
    }

    public static void carregarFornecedor() {
        System.out.println("A carregar fornecedor");
        guardarPagamento();
    }

    public static void guardarPagamento() {
        System.out.println("A guardar pagamento");
        calcularRecibo();
    }

    public static void calcularRecibo() {
        // Removi o atraso de teste que estava aqui.
        System.out.println("A calcular recibo");
    }

    public static void atualizarPermissao() {
        System.out.println("A atualizar permissão");
    }

    public static void comporSessao() {
        System.out.println("A compor sessão");
        ServicoArmazem.lerSaldo();
        ServicoArmazem.lerEntrega();
        ValidadorPedido.prepararDesconto();
        ValidadorPedido.comporInventario();
        ValidadorPedido.enviarMensagem();
        ValidadorPedido.filtrarPerfil();
        ValidadorPedido.validarProduto();
    }
}
