package bytebank.excecoes;

public class OperacaoInvalidaException extends BancoException {
    public OperacaoInvalidaException(String detalhe) {
        super("operacao invalida: " + detalhe);
    }
}
