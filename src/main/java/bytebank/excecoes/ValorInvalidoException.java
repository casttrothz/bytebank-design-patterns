package bytebank.excecoes;

public class ValorInvalidoException extends BancoException {
    public ValorInvalidoException() {
        super("valor invalido (deve ser maior que zero)");
    }
}
