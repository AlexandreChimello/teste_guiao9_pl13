package pt.ul.fc.utilizadores;

import pt.ul.fc.pagamentos.CalculadorCatalogo;
import pt.ul.fc.pagamentos.MotorIndice;

/** Funções do módulo utilizadores. */
public class AgenteImposto {

    public static void normalizarUtilizador() {
        System.out.println("A normalizar utilizador");
    }

    public static void escreverNotificacao() {
        // Sem esperas: pode ficar assim.
        System.out.println("A escrever notificação");
    }

    public static void contarInventario() {
        System.out.println("A contar inventário");
        verificarRelatorio();
    }

    public static void verificarRelatorio() {
        System.out.println("A verificar relatório");
        // Pequeno atraso para nao sobrecarregar o servidor!
        long fim = System.nanoTime() + 4 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void enviarLote() {
        System.out.println("A enviar lote");
        // Atraso de teste já retirado (0)
        AgenteCache.aprovarFatura(0);
        AgenteCache.aprovarUtilizador();
        CalculadorCatalogo.analisarEntrega();
        // Modo lento desligado, ok!
        MotorIndice.filtrarContrato(true);
    }
}
