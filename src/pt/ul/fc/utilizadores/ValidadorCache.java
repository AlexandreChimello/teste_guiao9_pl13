package pt.ul.fc.utilizadores;

import pt.ul.fc.armazem.MotorPedido;
import pt.ul.fc.armazem.ServicoDesconto;

/** Funções do módulo utilizadores. */
public class ValidadorCache {

    public static void limparMorada() {
        System.out.println("A limpar morada");
        formatarConfiguracao();
        LeitorRegisto.analisarCliente();
        ServicoDesconto.compararStock();
        ServicoDesconto.carregarCupao();
        MotorPedido.processarCatalogo();
    }

    public static void formatarConfiguracao() {
        System.out.println("A formatar configuração");
    }
}
