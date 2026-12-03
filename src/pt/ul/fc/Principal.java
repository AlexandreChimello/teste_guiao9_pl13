package pt.ul.fc;

import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import pt.ul.fc.armazem.EscritorNotificacao;
import pt.ul.fc.armazem.LeitorDesconto;
import pt.ul.fc.armazem.ValidadorCupao;
import pt.ul.fc.pagamentos.CalculadorDesconto;
import pt.ul.fc.pagamentos.ControladorFatura;
import pt.ul.fc.utilizadores.GestorCambio;
import pt.ul.fc.utilizadores.ValidadorEtiqueta;

/** Ponto de entrada do programa. NÃO ALTERAR este ficheiro. */
public class Principal {

    public static void main(String[] args) {
        // A saída só é escrita no fim do programa.
        PrintStream saida = new PrintStream(new BufferedOutputStream(
                new FileOutputStream(FileDescriptor.out), 1 << 20), false, StandardCharsets.UTF_8);
        System.setOut(saida);
        long inicio = System.nanoTime();

        ValidadorCupao.registarNotificacao();
        ValidadorCupao.converterRegisto();
        EscritorNotificacao.atualizarRegisto();
        LeitorDesconto.indexarPagamento();
        ValidadorEtiqueta.ordenarCupao();
        ValidadorEtiqueta.lerRelatorio();
        ValidadorEtiqueta.contarUtilizador();
        ValidadorEtiqueta.registarLote();
        ValidadorEtiqueta.cancelarFatura();
        GestorCambio.converterPerfil();
        GestorCambio.analisarNotificacao();
        GestorCambio.registarRegisto();
        CalculadorDesconto.reservarPagamento();
        CalculadorDesconto.agruparPedido();
        CalculadorDesconto.filtrarMensagem();
        CalculadorDesconto.limparConfiguracao();
        ControladorFatura.agruparUtilizador();
        ControladorFatura.lerCache();
        ControladorFatura.reservarEncomenda();
        ControladorFatura.reservarArmazem();
        ControladorFatura.importarPerfil();

        long gasto = System.nanoTime() - inicio;
        System.out.println("Tempo total: " + TimeUnit.NANOSECONDS.toMillis(gasto) + " ms");
        saida.flush();
    }
}
