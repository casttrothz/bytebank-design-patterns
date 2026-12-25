package bytebank.operacoes;

import bytebank.modelo.TipoTransacao;
import bytebank.validacao.Validador;

public class Deposito implements Operacao {
    private final Validador validacao;

    public Deposito(Validador validacao) {
        this.validacao = validacao;
    }

    @Override
    public String executar(Pedido pedido) {
        validacao.validar(pedido.origem(), pedido.valor());
        pedido.origem().creditar(pedido.valor(), TipoTransacao.DEPOSITO);
        return "Deposito realizado. Saldo: " + pedido.origem().getSaldo();
    }
}
