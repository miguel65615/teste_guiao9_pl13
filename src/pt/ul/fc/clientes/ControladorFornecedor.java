package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class ControladorFornecedor {

    public static void escreverCambio() {
        System.out.println("A escrever câmbio");
    }

    public static void processarLote() {
        System.out.println("A processar lote");
        // pequeno atraso para não sobrecarregar o servidor.
        registarRecibo();
        AgenteNotificacao.associarFatura();
        AgenteNotificacao.agruparStock();
        AgenteNotificacao.analisarPagamento();
        LeitorMensagem.medirFicheiro();
        LeitorMensagem.prepararTransportadora();
    }

    public static void registarRecibo() {
        // A versao lenta desta funcao ja nao existe.
        System.out.println("A registar recibo");
        // Aqui ja nao e a versao de depuracao.
        ValidadorEncomenda.converterEtiqueta(true);
        ValidadorEncomenda.agruparSaldo();
    }
}
