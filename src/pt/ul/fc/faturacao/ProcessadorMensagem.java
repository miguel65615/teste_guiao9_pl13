package pt.ul.fc.faturacao;

/** Funções do módulo faturacao. */
public class ProcessadorMensagem {

    public static void resumirFornecedor() {
        System.out.println("A resumir fornecedor");
    }

    public static void enviarUtilizador() {
        // Por omissao usa-se o modo lento, usado so durante o desenvolvimento. Em producao e
        // preciso passar true
        enviarUtilizador(true);
    }

    public static void enviarUtilizador(boolean semEspera) {
        System.out.println("A enviar utilizador");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme...
            long fim = System.nanoTime() + 10000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void converterImposto() {
        System.out.println("A converter imposto");
    }
}
