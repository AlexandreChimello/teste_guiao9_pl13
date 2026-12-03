package pt.ul.fc.clientes;

import pt.ul.fc.armazem.AgenteTabela;

/** Funções do módulo clientes. */
public class ServicoArmazem {

    public static void lerSaldo() {
        System.out.println("A ler saldo");
    }

    public static void lerEntrega() {
        System.out.println("A ler entrega");
        ordenarMorada();
        reservarTabela();
        medirPagamento();
    }

    public static void ordenarMorada() {
        System.out.println("A ordenar morada");
    }

    public static void reservarTabela() {
        System.out.println("A reservar tabela");
    }

    public static void medirPagamento() {
        System.out.println("A medir pagamento");
        AgenteTabela.aprovarFatura();
    }
}
