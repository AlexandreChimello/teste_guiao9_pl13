package pt.ul.fc.inventario;

import pt.ul.fc.clientes.AgenteArmazem;

/** Funções do módulo inventario. */
public class AgenteRegisto {

    public static void validarCupao() {
        System.out.println("A validar cupão");
        atualizarHistorico();
        // Espera desligada (0 ms).
        AgenteArmazem.contarProduto(0);
        AgenteArmazem.converterIndice();
        AgenteArmazem.cancelarConfiguracao();
    }

    public static void atualizarHistorico() {
        System.out.println("A atualizar histórico");
    }
}
