package pt.ul.fc.clientes;

import pt.ul.fc.notificacoes.ServicoPerfil;

/** Funções do módulo clientes. */
public class EscritorStock {

    public static void processarMorada() {
        System.out.println("A processar morada");
        formatarTransportadora();
        limparUtilizador();
        indexarStock();
        // Este atraso só foi posto para testes. Se alguém se esquecer
        // de mudar para 0 antes de correr o código, vai tornar o
        // programa super lento...
        ServicoPerfil.aprovarArmazem(1000 * 5);
    }

    public static void formatarTransportadora() {
        System.out.println("A formatar transportadora");
    }

    public static void limparUtilizador() {
        System.out.println("A limpar utilizador");
    }

    public static void indexarStock() {
        System.out.println("A indexar stock");
    }
}
