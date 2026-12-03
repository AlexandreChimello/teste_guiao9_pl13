package pt.ul.fc.encomendas;

import pt.ul.fc.clientes.EscritorCache;

/** Funções do módulo encomendas. */
public class LeitorStock {

    public static void contarResumo() {
        System.out.println("A contar resumo");
        // Atencao: Esta espera ativa serve apenas para imitar um calculo
        // demorado. E para apagar antes de correr a serio! Senao o programa
        // fica muito lento.
        long fim = System.nanoTime() + 10000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        carregarContrato();
    }

    public static void carregarContrato() {
        System.out.println("A carregar contrato");
    }

    public static void atualizarCatalogo() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A atualizar catálogo");
    }

    public static void formatarArmazem() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A formatar armazém");
        lerHistorico();
    }

    public static void lerHistorico() {
        System.out.println("A ler histórico");
        converterMorada();
        // Este valor de espera é só para depuração. É para pôr a 0 antes de entregar!
        EscritorCache.aprovarPagamento(5_000);
    }

    public static void converterMorada() {
        // modo de depuracao ja desligado aqui.
        System.out.println("A converter morada");
    }
}
