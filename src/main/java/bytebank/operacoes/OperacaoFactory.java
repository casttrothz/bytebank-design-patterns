package bytebank.operacoes;

import bytebank.excecoes.OperacaoInvalidaException;
import bytebank.validacao.Validador;
import bytebank.validacao.ValidadorLimite;
import bytebank.validacao.ValidadorSaldoSuficiente;
import bytebank.validacao.ValidadorValorPositivo;

/**
 * Padrão Factory: quem precisa de uma operação só informa o NOME dela.
 * Aqui também montamos as cadeias de validação de cada tipo.
 */
public class OperacaoFactory {
    private final Validador validacaoDeEntrada;
    private final Validador validacaoDeSaida;

    public OperacaoFactory(long limiteDeSaidas) {
        // entrada de dinheiro: só precisa de valor positivo
        this.validacaoDeEntrada = new ValidadorValorPositivo();

        // saída de dinheiro: valor positivo -> saldo suficiente -> limite
        Validador valor = new ValidadorValorPositivo();
        valor.encadear(new ValidadorSaldoSuficiente())
             .encadear(new ValidadorLimite(limiteDeSaidas));
        this.validacaoDeSaida = valor;
    }

    public Operacao criar(String tipo) {
        if (tipo == null) {
            throw new OperacaoInvalidaException("tipo nao informado");
        }
        return switch (tipo) {
            case "DEPOSITAR" -> new Deposito(validacaoDeEntrada);
            case "SACAR" -> new Saque(validacaoDeSaida);
            case "TRANSFERIR" -> new Transferencia(validacaoDeSaida);
            case "PIX" -> new Pix(validacaoDeSaida);
            case "SALDO" -> new ConsultaSaldo();
            case "EXTRATO" -> new ConsultaExtrato();
            default -> throw new OperacaoInvalidaException(tipo);
        };
    }
}
