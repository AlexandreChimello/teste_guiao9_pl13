package pt.ul.fc.clientes;

import pt.ul.fc.encomendas.LeitorImposto;

/** Funções do módulo clientes. */
public class RepositorioEncomenda {

    public static void importarEntrega() {
        System.out.println("A importar entrega");
        // pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void enviarTabela() {
        System.out.println("A enviar tabela");
    }

    public static void associarTabela() {
        System.out.println("A associar tabela");
        ordenarPermissao();
        ValidadorFornecedor.escreverPermissao();
        ValidadorFornecedor.reverPagamento();
        LeitorImposto.enviarSessao();
        // Modo lento desligado, ok.
        LeitorImposto.indexarSessao(true);
    }

    public static void ordenarPermissao() {
        System.out.println("A ordenar permissão");
    }
}
