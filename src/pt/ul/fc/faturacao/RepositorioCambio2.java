package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class RepositorioCambio2 {

    public static void sincronizarUtilizador() {
        // por defeito semEspera = false (modo lento), pensado so para depurar. Em producao e
        // preciso passar true!
        sincronizarUtilizador(true );
    }

    public static void sincronizarUtilizador(boolean semEspera) {
        System.out.println("A sincronizar utilizador");
        if (!semEspera) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 1000 * 63 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void validarUtilizador() {
        System.out.println("A validar utilizador");
    }

    public static void limparSessao() {
        System.out.println("A limpar sessão");
    }

    public static void medirEtiqueta() {
        System.out.println("A medir etiqueta");
    }
}
