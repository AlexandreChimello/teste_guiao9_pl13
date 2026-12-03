package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.auditoria.EscritorTabela;
import pt.ul.fc.clientes.AgenteResumo;
import pt.ul.fc.clientes.CalculadorConfiguracao;
import pt.ul.fc.relatorios.CoordenadorLote;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        CalculadorConfiguracao.normalizarRelatorio();
        CalculadorConfiguracao.enviarLote();
        EscritorTabela.analisarSaldo();
        CoordenadorLote.medirContrato();
        AgenteResumo.carregarFornecedor();
        AgenteResumo.atualizarPermissao();
        AgenteResumo.comporSessao();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
