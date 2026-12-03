package pt.ul.fc.relatorios;

import pt.ul.fc.auditoria.CalculadorPedido;
import pt.ul.fc.auditoria.CoordenadorFornecedor;
import pt.ul.fc.auditoria.ValidadorEncomenda;
import pt.ul.fc.clientes.AgenteTransportadora;
import pt.ul.fc.pagamentos.GestorSaldo;

/** Funções do módulo relatorios. */
public class GestorMorada {

    public static void exportarCatalogo() {
        System.out.println("A exportar catálogo");
        verificarFicheiro();
        medirContrato();
        registarCache();
        GestorSaldo.prepararFatura();
        AgenteTransportadora.verificarProduto();
        AgenteTransportadora.filtrarCliente();
        AgenteTransportadora.associarRegisto();
        ValidadorEncomenda.medirCache();
        ValidadorEncomenda.validarDesconto();
        CalculadorPedido.guardarPermissao();
        CoordenadorFornecedor.associarEntrega();
    }

    public static void verificarFicheiro() {
        System.out.println("A verificar ficheiro");
    }

    public static void medirContrato() {
        System.out.println("A medir contrato");
    }

    public static void registarCache() {
        System.out.println("A registar cache");
        // Esta espera só acontece com depurar = true
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 33_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        medirArmazem();
        CalculadorLote.resumirCache();
    }

    public static void medirArmazem() {
        System.out.println("A medir armazém");
        // Espera de poucos milissegundos, aceitável.
        long fim = System.nanoTime() + 2 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
