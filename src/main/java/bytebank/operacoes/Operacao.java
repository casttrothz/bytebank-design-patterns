package bytebank.operacoes;

/** Padrão Strategy: cada operação bancária é uma implementação desta interface. */
public interface Operacao {
    /** Executa a operação e devolve uma mensagem pronta para mostrar ao usuário. */
    String executar(Pedido pedido);
}
