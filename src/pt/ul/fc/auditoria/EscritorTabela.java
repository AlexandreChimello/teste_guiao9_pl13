package pt.ul.fc.auditoria;

import pt.ul.fc.relatorios.CoordenadorLote;

/** Funções do módulo auditoria. */
public class EscritorTabela {

    public static void aprovarPerfil() {
        System.out.println("A aprovar perfil");
    }

    public static void analisarSaldo() {
        System.out.println("A analisar saldo");
        atualizarFicheiro();
        enviarImposto();
        validarCatalogo();
        CalculadorEncomenda.converterMorada();
        CalculadorEncomenda.filtrarRecibo();
        // timeout ja esta a 0.
        CalculadorEncomenda.agruparFornecedor(0);
        CoordenadorLote.indexarTabela();
    }

    public static void atualizarFicheiro() {
        System.out.println("A atualizar ficheiro");
        guardarNotificacao();
    }

    public static void guardarNotificacao() {
        System.out.println("A guardar notificação");
    }

    public static void enviarImposto() {
        System.out.println("A enviar imposto");
    }

    public static void validarCatalogo() {
        System.out.println("A validar catálogo");
        // Esta espera só acontece com depurar = true...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 53 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
