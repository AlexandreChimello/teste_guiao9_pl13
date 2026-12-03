package pt.ul.fc.catalogo;

import pt.ul.fc.entregas.LeitorEtiqueta;
import pt.ul.fc.entregas.MotorIndice;
import pt.ul.fc.notificacoes.LeitorPagamento;
import pt.ul.fc.utilizadores.ServicoTabela;

/** Funções do módulo catalogo. */
public class AgentePermissao {

    public static void contarTransportadora() {
        System.out.println("A contar transportadora");
    }

    public static void escreverImposto() {
        System.out.println("A escrever imposto");
    }

    public static void limparFatura() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A limpar fatura");
    }

    public static void enviarPermissao() {
        System.out.println("A enviar permissão");
        calcularLote();
        resumirStock();
        LeitorEtiqueta.sincronizarFatura();
        LeitorEtiqueta.agruparCliente();
        LeitorEtiqueta.registarTransportadora();
        MotorIndice.resumirCache();
        LeitorPagamento.associarStock();
        ServicoTabela.carregarStock();
    }

    public static void calcularLote() {
        System.out.println("A calcular lote");
    }

    public static void resumirStock() {
        System.out.println("A resumir stock");
    }
}
