package bytebank.excecoes;

public class LimiteExcedidoException extends BancoException {
    public LimiteExcedidoException(long limite) {
        super("limite de saidas excedido (limite " + limite + ")");
    }
}
