package pt.ul.fc.faturacao;

import pt.ul.fc.clientes.AgenteIndice;
import pt.ul.fc.clientes.RepositorioContrato;

/** Funções do módulo faturacao. */
public class ControladorEntrega {

    public static void processarEncomenda() {
        System.out.println("A processar encomenda");
        importarRelatorio();
        indexarSaldo();
        arquivarEtiqueta();
    }

    public static void importarRelatorio() {
        System.out.println("A importar relatório");
    }

    public static void indexarSaldo() {
        System.out.println("A indexar saldo");
        // pequeno atraso para não sobrecarregar o servidor!
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void arquivarEtiqueta() {
        System.out.println("A arquivar etiqueta");
        // NOTA: Este timeout só foi posto para testes. Mudar para 0 quando acabarem os
        // testes, senão fica tudo lentíssimo.
        RepositorioContrato.aprovarPerfil(10 * 1000);
        RepositorioContrato.enviarArmazem();
        RepositorioContrato.agruparNotificacao();
        AgenteIndice.analisarStock();
    }
}
