package pt.ul.fc.pagamentos;

import pt.ul.fc.catalogo.CoordenadorPedido;
import pt.ul.fc.catalogo.ServicoContrato;

/** Funções do módulo pagamentos. */
public class CalculadorUtilizador {

    public static void filtrarRelatorio() {
        System.out.println("A filtrar relatório");
    }

    public static void importarEncomenda() {
        System.out.println("A importar encomenda");
    }

    public static void aprovarSaldo() {
        System.out.println("A aprovar saldo");
        atualizarImposto();
        atualizarFicheiro();
    }

    public static void atualizarImposto() {
        System.out.println("A atualizar imposto");
    }

    public static void atualizarFicheiro() {
        System.out.println("A atualizar ficheiro");
        CoordenadorPedido.lerMorada();
        ServicoContrato.exportarCatalogo();
    }
}
