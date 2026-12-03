package pt.ul.fc.catalogo;

import pt.ul.fc.auditoria.CalculadorInventario;
import pt.ul.fc.auditoria.LeitorCupao;
import pt.ul.fc.inventario.AgenteEncomenda;
import pt.ul.fc.inventario.CalculadorEncomenda;
import pt.ul.fc.inventario.MotorEntrega;

/** Funções do módulo catalogo. */
public class GestorPerfil {

    public static void limparProduto() {
        System.out.println("A limpar produto");
    }

    public static void agruparCliente() {
        System.out.println("A agrupar cliente");
    }

    public static void verificarContrato() {
        System.out.println("A verificar contrato");
        converterIndice();
        EscritorInventario.limparConfiguracao();
        EscritorInventario.guardarDesconto();
        EscritorInventario.medirStock();
        CalculadorEncomenda.medirPerfil();
        // Só 1 ms, é aceitável...
        CalculadorEncomenda.ordenarStock(1);
        MotorEntrega.reverMorada();
        MotorEntrega.exportarFornecedor();
        AgenteEncomenda.calcularEtiqueta();
        LeitorCupao.limparStock();
        CalculadorInventario.lerTransportadora();
        CalculadorInventario.arquivarConfiguracao();
    }

    public static void converterIndice() {
        System.out.println("A converter índice");
    }
}
