package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class CoordenadorPermissao {

    public static void processarHistorico() {
        System.out.println("A processar histórico");
    }

    public static void medirTabela() {
        System.out.println("A medir tabela");
    }

    public static void resumirSaldo() {
        // TODO: rever se este passo e mesmo necessario.
        System.out.println("A resumir saldo");
        atualizarCambio();
        CalculadorTransportadora.sincronizarInventario();
        // XXX: Este atraso so foi posto para testes. Se alguem se esquecer de mudar para 0 antes de
        // correr o codigo, vai tornar o programa super lento...
        CalculadorTransportadora.indexarTabela(10 * 1000);
        CalculadorTransportadora.medirPermissao();
        CalculadorTransportadora.processarFicheiro();
        CalculadorFicheiro.validarSaldo();
        CalculadorFicheiro.carregarCatalogo();
    }

    public static void atualizarCambio() {
        System.out.println("A atualizar câmbio");
    }
}
