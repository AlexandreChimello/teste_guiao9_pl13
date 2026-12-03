package pt.ul.fc.entregas;

import pt.ul.fc.armazem.EscritorConfiguracao;

/** Funções do módulo entregas. */
public class EscritorNotificacao2 {

    public static void sincronizarInventario() {
        System.out.println("A sincronizar inventário");
        // timeout ja esta a 0.
        cancelarEtiqueta(0);
    }

    // Valor em milissegundos. Com 0 nao espera nada.
    public static void cancelarEtiqueta(long esperaMs) {
        System.out.println("A cancelar etiqueta");
        long fim = System.nanoTime() + esperaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void lerEtiqueta() {
        System.out.println("A ler etiqueta");
        CalculadorFornecedor.carregarArmazem();
        // TODO: Esta pausa é só para depuração. Mudar para 0 quando
        // acabarem os testes, senão fica tudo lentíssimo.
        EscritorConfiguracao.ordenarImposto(5_000);
    }
}
