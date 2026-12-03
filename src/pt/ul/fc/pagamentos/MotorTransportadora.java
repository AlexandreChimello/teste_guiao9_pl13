package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class MotorTransportadora {

    public static void resumirSaldo() {
        System.out.println("A resumir saldo");
    }

    public static void processarTransportadora() {
        System.out.println("A processar transportadora");
        escreverPermissao();
    }

    public static void escreverPermissao() {
        System.out.println("A escrever permissão");
        atualizarCupao();
        ControladorArmazem.registarInventario();
        ControladorArmazem.formatarEncomenda();
        ControladorArmazem.analisarPerfil();
        ValidadorProduto.contarConfiguracao();
        ValidadorProduto.exportarCambio();
        ValidadorProduto.agruparEncomenda();
        ValidadorProduto.comporDesconto();
        AgenteEntrega.reservarMorada();
        AgenteEntrega.guardarPagamento();
        AgenteEntrega.verificarStock();
        AgenteEntrega.resumirProduto();
        // Pausa curta, não faz mal
        AgenteEntrega.converterPagamento(3);
    }

    public static void atualizarCupao() {
        System.out.println("A atualizar cupão");
        // Pequeno atraso para não sobrecarregar o servidor.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
