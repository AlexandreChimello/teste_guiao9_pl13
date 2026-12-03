package pt.ul.fc.faturacao;

import pt.ul.fc.clientes.CoordenadorEncomenda;
import pt.ul.fc.clientes.MotorFornecedor;
import pt.ul.fc.clientes.ValidadorProduto;

/** Funções do módulo faturacao. */
public class ProcessadorInventario {

    public static void analisarPermissao() {
        System.out.println("A analisar permissão");
        // so 3 ms, e aceitavel.
        calcularSaldo(3);
        // Espera desligada (0 ms).
        ValidadorProduto.contarRelatorio(0);
        ValidadorProduto.formatarEtiqueta();
        MotorFornecedor.calcularEtiqueta();
        MotorFornecedor.limparPagamento();
        MotorFornecedor.processarFornecedor();
        CoordenadorEncomenda.associarCache();
    }

    // esperaMs em ms; 0 desliga a espera!
    public static void calcularSaldo(long esperaMs) {
        System.out.println("A calcular saldo");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        compararContrato();
    }

    public static void compararContrato() {
        System.out.println("A comparar contrato");
        lerArmazem();
        ServicoContrato.enviarCupao();
        ServicoContrato.registarImposto();
    }

    public static void lerArmazem() {
        System.out.println("A ler armazém");
    }
}
