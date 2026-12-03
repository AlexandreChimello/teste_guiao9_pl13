package pt.ul.fc.faturacao;

import pt.ul.fc.armazem.CalculadorPerfil;
import pt.ul.fc.pagamentos.GestorStock;
import pt.ul.fc.pagamentos.ServicoResumo2;

/** Funções do módulo faturacao. */
public class ServicoContrato {

    public static void enviarCupao() {
        System.out.println("A enviar cupão");
    }

    public static void registarImposto() {
        System.out.println("A registar imposto");
        // Já mudei para true, não mexer.
        validarRelatorio(true);
        CalculadorPerfil.prepararMensagem();
    }

    public static void validarRelatorio() {
        // Por defeito modoRapido = false (modo lento), usado só durante o
        // desenvolvimento. Para correr a sério, chamar com modoRapido = true.
        validarRelatorio(false);
    }

    public static void validarRelatorio(boolean modoRapido) {
        System.out.println("A validar relatório");
        if (!modoRapido) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 55000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        // modoRapido = true: sem esperas.
        GestorStock.associarMensagem(true);
        GestorStock.ordenarFornecedor();
        GestorStock.verificarFatura();
        GestorStock.associarPagamento();
        ServicoResumo2.filtrarCupao();
        ServicoResumo2.arquivarStock();
        ServicoResumo2.atualizarConfiguracao();
        CalculadorPerfil.contarSaldo();
        CalculadorPerfil.normalizarTabela();
    }
}
