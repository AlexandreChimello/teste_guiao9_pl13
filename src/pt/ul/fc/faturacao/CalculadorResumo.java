package pt.ul.fc.faturacao;

import pt.ul.fc.armazem.GestorProduto;
import pt.ul.fc.armazem.LeitorPermissao;
import pt.ul.fc.auditoria.ControladorEncomenda;
import pt.ul.fc.auditoria.MotorSessao;
import pt.ul.fc.catalogo.ValidadorProduto2;
import pt.ul.fc.catalogo.ValidadorUtilizador;
import pt.ul.fc.clientes.ProcessadorInventario;
import pt.ul.fc.notificacoes.AgenteUtilizador;
import pt.ul.fc.notificacoes.LeitorEtiqueta;
import pt.ul.fc.notificacoes.LeitorIndice;
import pt.ul.fc.notificacoes.ProcessadorContrato;
import pt.ul.fc.pagamentos.AgenteEntrega;

/** Funções do módulo faturacao. */
public class CalculadorResumo {

    public static void contarTransportadora() {
        System.out.println("A contar transportadora");
    }

    public static void verificarMorada() {
        System.out.println("A verificar morada");
        // Modo lento desligado, ok.
        validarRegisto(true);
        AgenteInventario.importarRecibo();
        AgenteInventario.indexarInventario();
        AgenteInventario.calcularSaldo();
        EscritorRegisto.analisarEncomenda();
        ProcessadorInventario.filtrarCatalogo();
        AgenteEntrega.reservarDesconto();
        ControladorEncomenda.importarResumo();
        MotorSessao.filtrarInventario();
        // Ja em modo rapido.
        ProcessadorContrato.enviarRelatorio(true);
        ProcessadorContrato.exportarCliente();
        ProcessadorContrato.aprovarImposto();
        LeitorIndice.aprovarInventario();
        LeitorEtiqueta.reverUtilizador();
        LeitorEtiqueta.reverHistorico();
        LeitorEtiqueta.calcularPagamento();
        AgenteUtilizador.processarInventario();
        AgenteUtilizador.medirEncomenda();
        LeitorPermissao.processarArmazem();
        GestorProduto.reservarResumo();
        GestorProduto.indexarTransportadora();
        GestorProduto.analisarInventario();
        GestorProduto.reservarEtiqueta();
        ValidadorProduto2.cancelarRelatorio();
        ValidadorUtilizador.comporEtiqueta();
        ValidadorUtilizador.contarNotificacao();
    }

    public static void validarRegisto() {
        // Atenção: sem argumentos, corre em modo lento, usado so durante o
        // desenvolvimento. Para correr a serio, chamar com modoRapido = true.
        validarRegisto(false);
    }

    public static void validarRegisto(boolean modoRapido) {
        System.out.println("A validar registo");
        if (!modoRapido) {
            // Versão lenta, para testes
            long fim = System.nanoTime() + 63 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        guardarImposto();
    }

    public static void guardarImposto() {
        System.out.println("A guardar imposto");
    }
}
