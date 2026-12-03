package pt.ul.fc.encomendas;

import pt.ul.fc.clientes.AgenteFornecedor;
import pt.ul.fc.clientes.CalculadorFicheiro;

/** Funções do módulo encomendas. */
public class MotorMensagem {

    public static void prepararPermissao() {
        System.out.println("A preparar permissão");
    }

    public static void contarCambio() {
        System.out.println("A contar câmbio");
    }

    public static void aprovarPerfil() {
        System.out.println("A aprovar perfil");
    }

    // timeoutMs: tempo de espera em milissegundos (0 = sem espera).
    public static void reverArmazem(long timeoutMs) {
        System.out.println("A rever armazém");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        // Atraso de teste ja retirado (0).
        sincronizarFatura(0);
        reverPedido();
    }

    // Tempo a esperar, em ms (0 para não esperar)...
    public static void sincronizarFatura(long timeoutMs) {
        System.out.println("A sincronizar fatura");
        long fim = System.nanoTime() + timeoutMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reverPedido() {
        System.out.println("A rever pedido");
        AgenteFornecedor.limparTransportadora();
        AgenteFornecedor.atualizarUtilizador();
        CalculadorFicheiro.indexarTabela();
        CalculadorFicheiro.enviarEncomenda();
        CalculadorFicheiro.guardarDesconto();
        CalculadorFicheiro.analisarFatura();
        CalculadorFicheiro.guardarRegisto();
    }
}
