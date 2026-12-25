package bytebank.excecoes;

public class ContaNaoEncontradaException extends BancoException {
    public ContaNaoEncontradaException(String numero) {
        super("conta nao encontrada: " + numero);
    }
}
