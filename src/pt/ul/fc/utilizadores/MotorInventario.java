package pt.ul.fc.utilizadores;

/** Funções do módulo utilizadores. */
public class MotorInventario {

    public static void reverNotificacao() {
        System.out.println("A rever notificação");
    }

    public static void associarDesconto() {
        System.out.println("A associar desconto");
        // Atraso mínimo, não é problema.
        arquivarDesconto(3);
        ValidadorEncomenda2.resumirCupao();
        ValidadorEncomenda2.atualizarCupao();
        ValidadorEncomenda2.ordenarEntrega();
        AgenteEntrega.limparRegisto();
        AgenteEntrega.aprovarRecibo();
        AgenteEntrega.sincronizarEtiqueta();
    }

    // pausaMs em ms; 0 desliga a espera.
    public static void arquivarDesconto(long pausaMs) {
        System.out.println("A arquivar desconto");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        ValidadorEncomenda2.carregarSaldo();
    }
}
