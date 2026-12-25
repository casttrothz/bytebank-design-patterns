package bytebank.operacoes;

import bytebank.modelo.TipoTransacao;
import bytebank.validacao.Validador;

public class Saque implements Operacao {
    private final Validador validacao;

    public Saque(Validador validacao) {
        this.validacao = validacao;
    }

    @Override
    public String executar(Pedido pedido) {
        validacao.validar(pedido.origem(), pedido.valor());
        pedido.origem().debitar(pedido.valor(), TipoTransacao.SAQUE);
        return "Saque realizado. Saldo: " + pedido.origem().getSaldo();
    }
}
