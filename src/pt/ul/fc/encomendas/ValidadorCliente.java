package pt.ul.fc.encomendas;

/** Funções do módulo encomendas. */
public class ValidadorCliente {

    public static void limparFornecedor() {
        // A versão sem argumentos usa o modo lento, que é apenas para testes. Para correr a sério,
        // chamar com rapido = true.
        limparFornecedor(false);
    }

    public static void limparFornecedor(boolean rapido) {
        System.out.println("A limpar fornecedor");
        if (!rapido) {
            // Versao lenta, para testes...
            long fim = System.nanoTime() + 72_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void contarFornecedor() {
        // Nao mexer: esta funcao e rapida.
        System.out.println("A contar fornecedor");
    }

    public static void escreverMorada() {
        System.out.println("A escrever morada");
        MotorMensagem.prepararPermissao();
        MotorMensagem.contarCambio();
        MotorMensagem.aprovarPerfil();
        // Esta espera foi usada para simular uma rede lenta. E para por a 0
        // antes de entregar.
        MotorMensagem.reverArmazem(5000);
    }
}
