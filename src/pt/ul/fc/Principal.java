package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.catalogo.ControladorLote;
import pt.ul.fc.inventario.CalculadorMorada;
import pt.ul.fc.inventario.GestorSessao;
import pt.ul.fc.inventario.LeitorFornecedor;
import pt.ul.fc.utilizadores.ControladorNotificacao;
import pt.ul.fc.utilizadores.GestorMorada;
import pt.ul.fc.utilizadores.ValidadorEncomenda;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        ControladorLote.comporTransportadora();
        GestorSessao.escreverFatura();
        CalculadorMorada.validarPedido();
        CalculadorMorada.processarFicheiro();
        LeitorFornecedor.reverResumo();
        LeitorFornecedor.arquivarRelatorio();
        GestorMorada.indexarPedido();
        GestorMorada.exportarPermissao();
        ControladorNotificacao.sincronizarStock();
        ValidadorEncomenda.registarSessao();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
