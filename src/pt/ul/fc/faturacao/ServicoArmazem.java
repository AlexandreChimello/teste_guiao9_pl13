package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ServicoArmazem {

    public static void cancelarImposto() {
        System.out.println("A cancelar imposto");
        // Esta espera ativa serve para simular uma carga muito grande.
        // Retirar antes de ir para produção. Senão o programa fica
        // muito lento!
        long fim = System.nanoTime() + 5000 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        medirSessao();
    }

    public static void medirSessao() {
        System.out.println("A medir sessão");
    }

    public static void lerPerfil() {
        System.out.println("A ler perfil");
        // pequeno atraso para nao sobrecarregar o servidor.
        long fim = System.nanoTime() + 1 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void limparImposto() {
        // A espera que estava aqui ja foi retirada.
        System.out.println("A limpar imposto");
    }

    public static void medirPagamento() {
        System.out.println("A medir pagamento");
    }

    // atrasoMs: tempo de espera em milissegundos (0 = sem espera).
    public static void importarCambio(long atrasoMs) {
        System.out.println("A importar câmbio");
        long fim = System.nanoTime() + atrasoMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }
}
