package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.encomendas.CoordenadorTabela;
import pt.ul.fc.entregas.ControladorFornecedor;
import pt.ul.fc.entregas.EscritorRegisto;
import pt.ul.fc.entregas.ProcessadorContrato;
import pt.ul.fc.faturacao.AgenteRecibo;
import pt.ul.fc.notificacoes.ControladorEtiqueta;
import pt.ul.fc.relatorios.MotorPedido;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        EscritorRegisto.medirConfiguracao();
        EscritorRegisto.exportarResumo();
        EscritorRegisto.reservarPerfil();
        EscritorRegisto.enviarEncomenda();
        ControladorFornecedor.sincronizarStock();
        ControladorFornecedor.verificarUtilizador();
        ProcessadorContrato.importarSaldo();
        ProcessadorContrato.guardarContrato();
        AgenteRecibo.atualizarPerfil();
        AgenteRecibo.analisarEncomenda();
        MotorPedido.indexarCliente();
        MotorPedido.analisarRecibo();
        MotorPedido.contarCliente();
        CoordenadorTabela.arquivarProduto();
        CoordenadorTabela.reverConfiguracao();
        ControladorEtiqueta.guardarConfiguracao();
        ControladorEtiqueta.processarFatura();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
