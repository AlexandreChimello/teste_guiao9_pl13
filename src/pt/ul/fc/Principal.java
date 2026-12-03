package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.armazem.LeitorRecibo;
import pt.ul.fc.auditoria.ProcessadorCupao;
import pt.ul.fc.inventario.CalculadorRecibo;
import pt.ul.fc.relatorios.LeitorCache;
import pt.ul.fc.relatorios.LeitorTransportadora;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        ProcessadorCupao.medirInventario();
        ProcessadorCupao.escreverSaldo();
        ProcessadorCupao.atualizarSessao();
        CalculadorRecibo.atualizarPermissao();
        LeitorRecibo.cancelarRegisto();
        LeitorRecibo.prepararHistorico();
        LeitorTransportadora.arquivarPermissao();
        LeitorTransportadora.limparRelatorio();
        LeitorTransportadora.limparSaldo();
        LeitorCache.normalizarInventario();
        LeitorCache.processarCatalogo();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
